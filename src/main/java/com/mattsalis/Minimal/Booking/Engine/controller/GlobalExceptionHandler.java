package com.mattsalis.Minimal.Booking.Engine.controller;

import com.mattsalis.Minimal.Booking.Engine.dto.ErrorDTO;
import com.mattsalis.Minimal.Booking.Engine.exceptions.FlightFullException;
import com.mattsalis.Minimal.Booking.Engine.exceptions.FlightNotFoundException;
import com.mattsalis.Minimal.Booking.Engine.exceptions.NoFlightsException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(FlightNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleFlightNotFoundException(FlightNotFoundException ex) {
        ErrorDTO errorDTO = new ErrorDTO("Flight Not Found", ex.getMessage());
        return ResponseEntity.status(404).body(errorDTO);
    }

    @ExceptionHandler(FlightFullException.class)
    public ResponseEntity<ErrorDTO> handleFlightFullException(FlightFullException ex) {
        ErrorDTO errorDTO = new ErrorDTO("Flight Full", ex.getMessage());
        return ResponseEntity.status(400).body(errorDTO);
    }

    @ExceptionHandler(NoFlightsException.class)
    public ResponseEntity<ErrorDTO> handleNoFlightsException(NoFlightsException ex) {
        ErrorDTO errorDTO = new ErrorDTO("No Flights Available", ex.getMessage());
        return ResponseEntity.status(404).body(errorDTO);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorDTO> handleIllegalArgumentException(IllegalArgumentException ex) {
        ErrorDTO errorDTO = new ErrorDTO("Invalid Argument", ex.getMessage());
        return ResponseEntity.status(400).body(errorDTO);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDTO> handleValidationException(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(e -> e.getField() + ": " + e.getDefaultMessage())
            .reduce((a, b) -> a + "; " + b)
            .orElse("Validation failed");
        ErrorDTO errorDTO = new ErrorDTO("Validation Error", message);
        return ResponseEntity.status(400).body(errorDTO);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorDTO> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        ErrorDTO errorDTO = new ErrorDTO("Invalid Request", "El formato del JSON no es válido o falta información requerida");
        return ResponseEntity.status(400).body(errorDTO);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDTO> handleGeneralException(Exception ex) {
        ErrorDTO errorDTO = new ErrorDTO("Internal Server Error", "Error interno del servidor: " + ex.getMessage());
        return ResponseEntity.status(500).body(errorDTO);
    }
}


