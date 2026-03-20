package com.example.RebBusBookingSystem.Repository;

import com.example.RebBusBookingSystem.Entity.Login;
import lombok.extern.java.Log;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoginRepository extends JpaRepository<Login, Integer> {
    Optional<Login> findByUserName(String userName);
}
