package com.mattsalis.Minimal.Booking.Engine.service;

import com.mattsalis.Minimal.Booking.Engine.dto.BookingRequest;
import com.mattsalis.Minimal.Booking.Engine.dto.FlightDTO;
import com.mattsalis.Minimal.Booking.Engine.exceptions.FlightFullException;
import com.mattsalis.Minimal.Booking.Engine.exceptions.FlightNotFoundException;
import com.mattsalis.Minimal.Booking.Engine.models.Booking;
import com.mattsalis.Minimal.Booking.Engine.models.Flight;
import com.mattsalis.Minimal.Booking.Engine.repository.BookingRepository;
import com.mattsalis.Minimal.Booking.Engine.repository.FlightRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private FlightRepository flightRepository;

    @InjectMocks
    private BookingService bookingService;

    @Test
    void cuandoVueloNoExiste() {
        UUID flightId = UUID.randomUUID();
        when(flightRepository.findByIdWithOptimisticLock(flightId)).thenReturn(Optional.empty());
        
        BookingRequest request = new BookingRequest();
        FlightDTO flightDTO = new FlightDTO();
        flightDTO.setIdVuelo(flightId);
        request.setFlight(flightDTO);
        request.setPassengerName("John Doe");

        FlightNotFoundException exception = assertThrows(FlightNotFoundException.class, () -> {
            bookingService.createBooking(request);
        });

        assertEquals("Vuelo no encontrado", exception.getMessage());
        verify(bookingRepository, never()).save(any(Booking.class));
    }

    @Test
    void cuandoVueloEstaLleno_entoncesRetorna400() {
        UUID flightId = UUID.randomUUID();
        Flight flight = new Flight();
        flight.setId(flightId);
        flight.setCapacidadTotal(Long.valueOf(2L));
        
        List<Booking> reservasLlenas = List.of(new Booking(), new Booking());

        when(flightRepository.findByIdWithOptimisticLock(flightId)).thenReturn(Optional.of(flight));
        when(bookingRepository.findByFlightId(flightId)).thenReturn(reservasLlenas);
        
        BookingRequest request = new BookingRequest();
        FlightDTO flightDTO = new FlightDTO(flight);
        request.setFlight(flightDTO);
        request.setPassengerName("John Doe");
        
        FlightFullException exception = assertThrows(FlightFullException.class, () -> {
            bookingService.createBooking(request);
        });

        assertEquals("No hay asientos disponibles para este vuelo", exception.getMessage());

        verify(bookingRepository, never()).save(any(Booking.class));
    }
}