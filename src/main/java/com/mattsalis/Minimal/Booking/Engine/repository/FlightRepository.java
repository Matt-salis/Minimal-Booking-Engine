package com.mattsalis.Minimal.Booking.Engine.repository;

import com.mattsalis.Minimal.Booking.Engine.models.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface FlightRepository extends JpaRepository<Flight, UUID> {
    @Query("SELECT f FROM Flight f LEFT JOIN Booking b ON b.flight.id = f.id GROUP BY f.id HAVING COUNT(b) < f.capacidadTotal")
    List<Flight> findAvailableFlights();

    @Lock(LockModeType.OPTIMISTIC)
    @Query("SELECT f FROM Flight f WHERE f.id = :id")
    Optional<Flight> findByIdWithOptimisticLock(@Param("id") UUID id);
}
