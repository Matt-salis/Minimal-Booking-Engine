package com.mattsalis.Minimal.Booking.Engine.service;

import com.mattsalis.Minimal.Booking.Engine.exceptions.NoFlightsException;
import com.mattsalis.Minimal.Booking.Engine.models.Flight;
import com.mattsalis.Minimal.Booking.Engine.repository.FlightRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FlightServiceTest {

    @Mock
    private FlightRepository flightRepository;

    @InjectMocks
    private FlightService flightService;

    @Test
    public void testGetAllFlights() {
        when(flightRepository.findAvailableFlights()).thenReturn(new ArrayList<>());

        NoFlightsException exception = assertThrows(NoFlightsException.class, () -> {
            flightService.getAllAvailableFlights();
        });

        assertEquals("No se encontraron vuelos disponibles", exception.getMessage());
    }
}
