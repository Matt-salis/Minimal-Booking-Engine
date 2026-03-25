package com.mattsalis.Minimal.Booking.Engine.dto;

import com.mattsalis.Minimal.Booking.Engine.models.Booking;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BookingRequest {

    @NotNull(message = "El vuelo no puede ser nulo")
    private FlightDTO flight;
    @NotBlank(message = "El nombre del pasajero no puede ser nulo o vacío")
    private String passengerName;

    public BookingRequest(FlightDTO flight, String passengerName) {
        this.flight = flight;
        this.passengerName = passengerName;
    }

    public  BookingRequest(Booking booking) {
        this.flight = new FlightDTO(booking.getFlight());
        this.passengerName = booking.getPassengerName();
    }

    public BookingRequest() {
    }

    public FlightDTO getFlight() {
        return flight;
    }

    public void setFlight(FlightDTO flight) {
        this.flight = flight;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }
}
