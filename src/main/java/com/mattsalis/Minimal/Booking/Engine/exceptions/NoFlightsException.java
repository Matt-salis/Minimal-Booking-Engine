package com.mattsalis.Minimal.Booking.Engine.exceptions;

public class NoFlightsException extends Exception {
    public NoFlightsException(String noSeEncontraronVuelosDisponibles) {
        	super(noSeEncontraronVuelosDisponibles);
    }
}
