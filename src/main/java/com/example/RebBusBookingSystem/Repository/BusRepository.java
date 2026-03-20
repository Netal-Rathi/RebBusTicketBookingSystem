package com.example.RebBusBookingSystem.Repository;

import com.example.RebBusBookingSystem.Entity.Booking;
import com.example.RebBusBookingSystem.Entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BusRepository extends JpaRepository<Bus, Integer> {
    List<Bus> findBySourceIgnoreCaseAndDestinationIgnoreCase(String source, String destination);
}
