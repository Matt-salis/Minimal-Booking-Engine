package com.mattsalis.Minimal.Booking.Engine.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.DialectOverride;

import java.util.UUID;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @NotNull(message = "El vuelo no puede ser nulo")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "flight_id")
    private Flight flight;

    @NotBlank(message = "El nombre del pasajero no puede ser nulo o vacío")
    private String passengerName;

    @Version
    private Long version;


    public Booking(UUID id, Flight flight_id, String passengerName) {
        this.id = id;
        this.flight = flight_id;
        this.passengerName = passengerName;
    }

    public Booking() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight_id) {
        this.flight = flight_id;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passenger_name) {
        this.passengerName = passenger_name;
    }
}
