package com.mattsalis.Minimal.Booking.Engine.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

@Entity
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @NotBlank(message = "El origen no puede ser nulo o vacío")
    private String origen;

    @NotBlank(message = "El destino no puede ser nulo o vacío")
    private String destino;

    @NotNull(message = "La capacidad total no puede ser nula")
    @Positive(message = "La capacidad total debe ser mayor a 0")
    private Long capacidadTotal;

    @Version
    private Long version;

    public Flight(UUID id, String origen, String destino, Long capacidadTotal) {
        this.id = id;
        this.origen = origen;
        this.destino = destino;
        this.capacidadTotal = capacidadTotal;
    }

    public Flight() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public Long getCapacidadTotal() {
        return capacidadTotal;
    }

    public void setCapacidadTotal(Long capacidad_total) {
        this.capacidadTotal = capacidad_total;
    }
}
