package com.mattsalis.Minimal.Booking.Engine.controller;

import com.mattsalis.Minimal.Booking.Engine.dto.BookingRequest;
import com.mattsalis.Minimal.Booking.Engine.dto.BookingResponse;
import com.mattsalis.Minimal.Booking.Engine.dto.FlightDTO;
import com.mattsalis.Minimal.Booking.Engine.exceptions.FlightFullException;
import com.mattsalis.Minimal.Booking.Engine.exceptions.FlightNotFoundException;
import com.mattsalis.Minimal.Booking.Engine.exceptions.NoFlightsException;
import com.mattsalis.Minimal.Booking.Engine.service.BookingService;
import com.mattsalis.Minimal.Booking.Engine.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class BookingController {

    @Autowired
    BookingService bookingService;

    @Autowired
    FlightService flightService;

    @GetMapping("/flights")
    public List<FlightDTO> getFlights() throws NoFlightsException {
        return flightService.getAllAvailableFlights();
    }

    @PostMapping("/bookings")
    public BookingResponse newBooking(@Valid @RequestBody BookingRequest bookingRequest) throws FlightFullException, FlightNotFoundException {
        bookingService.createBooking(bookingRequest);
        return new BookingResponse("Reserva creada exitosamente");
    }
}
