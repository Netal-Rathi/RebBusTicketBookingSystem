package com.example.RebBusBookingSystem.Repository;

import com.example.RebBusBookingSystem.Entity.Booking;
import com.example.RebBusBookingSystem.Entity.Passanger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PassangerRepository extends JpaRepository<Passanger, Integer> {
}
