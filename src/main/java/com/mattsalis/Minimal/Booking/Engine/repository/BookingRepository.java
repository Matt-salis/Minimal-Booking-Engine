package com.mattsalis.Minimal.Booking.Engine.repository;

import com.mattsalis.Minimal.Booking.Engine.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface BookingRepository extends JpaRepository<Booking, UUID> {

    List<Booking> findByFlightId(UUID flightId);
}
