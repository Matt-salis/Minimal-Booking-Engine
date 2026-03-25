package com.mattsalis.Minimal.Booking.Engine.dto;

import java.time.LocalDateTime;

public class ErrorDTO {
    private String message;
    private String error;
    private LocalDateTime timestamp = LocalDateTime.now();

    public ErrorDTO(String message, String error) {
        this.message = message;
        this.error = error;
    }

    public ErrorDTO() {
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
