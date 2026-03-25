package com.mattsalis.Minimal.Booking.Engine.service;

import com.mattsalis.Minimal.Booking.Engine.dto.FlightDTO;
import com.mattsalis.Minimal.Booking.Engine.exceptions.NoFlightsException;
import com.mattsalis.Minimal.Booking.Engine.models.Flight;
import com.mattsalis.Minimal.Booking.Engine.repository.FlightRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class FlightService {
    private static final Logger log = LoggerFactory.getLogger(BookingService.class);
    @Autowired
    FlightRepository flightRepository;

    public List<FlightDTO> getAllAvailableFlights() throws NoFlightsException {
        List<Flight> flights = flightRepository.findAvailableFlights();
        List<FlightDTO> availableFlights = flights.stream().map(FlightDTO::new).toList();
        if (availableFlights.isEmpty()) {
            log.error("No se encontraron vuelos disponibles. {}", LocalDateTime.now());
            throw new NoFlightsException("No se encontraron vuelos disponibles");
        }
        return availableFlights;
    }
}
