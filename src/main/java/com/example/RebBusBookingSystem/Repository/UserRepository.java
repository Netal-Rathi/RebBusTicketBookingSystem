package com.example.RebBusBookingSystem.Repository;

import com.example.RebBusBookingSystem.Entity.Booking;

import com.example.RebBusBookingSystem.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
}
