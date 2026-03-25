package com.mattsalis.Minimal.Booking.Engine.dto;

public class BookingResponse {
    private String message;

    public BookingResponse(String message) {
        this.message = message;
    }

    public BookingResponse() {
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
