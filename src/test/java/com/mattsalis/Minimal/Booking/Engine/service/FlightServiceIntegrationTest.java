package com.mattsalis.Minimal.Booking.Engine.service;

import com.mattsalis.Minimal.Booking.Engine.dto.FlightDTO;
import com.mattsalis.Minimal.Booking.Engine.exceptions.NoFlightsException;
import com.mattsalis.Minimal.Booking.Engine.models.Booking;
import com.mattsalis.Minimal.Booking.Engine.models.Flight;
import com.mattsalis.Minimal.Booking.Engine.repository.BookingRepository;
import com.mattsalis.Minimal.Booking.Engine.repository.FlightRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class FlightServiceIntegrationTest {
    @Autowired
    private FlightService flightService;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Test
    public void testGetAllFlights_ConDatosReales() throws NoFlightsException {
        Flight v1 = new Flight();
        v1.setOrigen("EZE");
        v1.setDestino("SCL");
        v1.setCapacidadTotal(88L);
        Flight vuelo = flightRepository.save(v1);

        Booking reserva1 = new Booking();
        reserva1.setFlight(vuelo);
        reserva1.setPassengerName("John Doe");
        bookingRepository.save(reserva1);

        List<FlightDTO> vuelos = flightService.getAllAvailableFlights();

        assertFalse(vuelos.isEmpty());
        assertEquals(1, vuelos.size());
        assertEquals(88L, vuelos.get(0).getCapacidadTotal());
    }

    @Test
    public void testGetAllFlights_NoHayVuelos() throws NoFlightsException {
        Flight v1 = new Flight();
        v1.setOrigen("EZE");
        v1.setDestino("SCL");
        v1.setCapacidadTotal(2L);
        Flight vuelo = flightRepository.save(v1);

        Booking reserva1 = new Booking();
        reserva1.setFlight(vuelo);
        reserva1.setPassengerName("John Doe");
        bookingRepository.save(reserva1);

        Booking reserva2 = new Booking();
        reserva2.setFlight(vuelo);
        reserva2.setPassengerName("Jane Doe");
        bookingRepository.save(reserva2);

        NoFlightsException exception = assertThrows(NoFlightsException.class, () -> {;
            flightService.getAllAvailableFlights();
        });
        
        assertEquals("No se encontraron vuelos disponibles", exception.getMessage());
    }
}
