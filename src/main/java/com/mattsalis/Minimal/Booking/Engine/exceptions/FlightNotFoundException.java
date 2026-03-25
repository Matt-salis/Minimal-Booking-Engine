package com.mattsalis.Minimal.Booking.Engine.exceptions;

public class FlightNotFoundException extends Exception {
    public FlightNotFoundException(String vueloNoEncontrado) {
        super(vueloNoEncontrado);
    }
}
