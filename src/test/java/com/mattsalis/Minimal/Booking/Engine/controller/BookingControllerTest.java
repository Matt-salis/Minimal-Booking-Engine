package com.mattsalis.Minimal.Booking.Engine.controller;

import com.mattsalis.Minimal.Booking.Engine.models.Booking;
import com.mattsalis.Minimal.Booking.Engine.models.Flight;
import com.mattsalis.Minimal.Booking.Engine.repository.BookingRepository;
import com.mattsalis.Minimal.Booking.Engine.repository.FlightRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class BookingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Test
    void postBooking_cuandoVueloLleno_retorna400() throws Exception {
        Flight flight = flightRepository.save(new Flight(null, "EZE", "SCL", 1L));
        Booking booking = new Booking(null, flight, "John Doe");
        bookingRepository.save(booking);

        mockMvc.perform(post("/api/v1/bookings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"flight\":{\"idVuelo\":\"" + flight.getId() + "\"},\"passengerName\":\"Ana\"}"))
                .andExpect(status().isBadRequest());
    }
}