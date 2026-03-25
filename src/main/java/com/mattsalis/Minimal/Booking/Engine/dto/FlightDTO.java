package com.mattsalis.Minimal.Booking.Engine.dto;

import com.mattsalis.Minimal.Booking.Engine.models.Flight;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public class FlightDTO {
    private UUID idVuelo;
    @NotBlank(message = "El origen no puede ser nulo o vacío")
    private String origen;
    @NotBlank(message = "El destino no puede ser nulo o vacío")
    private String destino;
    @NotBlank(message = "La capacidad total no puede ser nula o vacía")
    private Long capacidadTotal;

    public FlightDTO(UUID id, String origen, String destino, Long capacidadTotal) {
        this.idVuelo = id;
        this.origen = origen;
        this.destino = destino;
        this.capacidadTotal = capacidadTotal;
    }

    public FlightDTO(Flight flight) {
        this.idVuelo = flight.getId();
        this.origen = flight.getOrigen();
        this.destino = flight.getDestino();
        this.capacidadTotal = flight.getCapacidadTotal();
    }

    public FlightDTO() {
    }

    public UUID getIdVuelo() {
        return idVuelo;
    }

    public void setIdVuelo(UUID idVuelo) {
        this.idVuelo = idVuelo;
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

    public void setCapacidad_total(Long capacidad_total) {
        this.capacidadTotal = capacidad_total;
    }
}
