package com.mattsalis.Minimal.Booking.Engine.service;

import com.mattsalis.Minimal.Booking.Engine.dto.BookingRequest;
import com.mattsalis.Minimal.Booking.Engine.exceptions.FlightFullException;
import com.mattsalis.Minimal.Booking.Engine.exceptions.FlightNotFoundException;
import com.mattsalis.Minimal.Booking.Engine.models.Booking;
import com.mattsalis.Minimal.Booking.Engine.models.Flight;
import com.mattsalis.Minimal.Booking.Engine.repository.BookingRepository;
import com.mattsalis.Minimal.Booking.Engine.repository.FlightRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BookingService {

    private static final Logger log = LoggerFactory.getLogger(BookingService.class);
    @Autowired
    BookingRepository bookingRepository;

    @Autowired
    FlightRepository flightRepository;

    @Transactional
    public void createBooking(BookingRequest bookingRequest) throws FlightFullException, FlightNotFoundException {
        Flight flight;
        UUID flightId = bookingRequest.getFlight() != null ? bookingRequest.getFlight().getIdVuelo() : null;
        if (flightId == null) {
            log.error("El ID del vuelo es nulo en la solicitud de reserva. {}", LocalDateTime.now());
            throw new FlightNotFoundException("El ID del vuelo no puede ser nulo");
        }
        Optional<Flight> flightOptional = flightRepository.findByIdWithOptimisticLock(flightId);
        if (flightOptional.isEmpty()) {
            log.error("Vuelo con ID {} no encontrado. {}", flightId, LocalDateTime.now());
            throw new FlightNotFoundException("Vuelo no encontrado");
        }
        flight = flightOptional.get();
        List<Booking> reservasDelVuelo = bookingRepository.findByFlightId(flightId);
        if (reservasDelVuelo.size() >= flight.getCapacidadTotal()) {
            log.error("Vuelo con ID {} está lleno. Capacidad total: {}. Reservas actuales: {}. {}", flightId, flight.getCapacidadTotal(), reservasDelVuelo.size(), LocalDateTime.now());
            throw new FlightFullException("No hay asientos disponibles para este vuelo");
        }
        Booking newBooking = new Booking(null, flight, bookingRequest.getPassengerName());
        bookingRepository.save(newBooking);
    }

    public List<Booking> getBookingsForFlight(UUID flightId) {
        return bookingRepository.findByFlightId(flightId);
    }
}
