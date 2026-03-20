package com.example.RebBusBookingSystem.GlobalExceptionHandler;

import org.springframework.data.jpa.repository.JpaRepository;

public class UserNameNotFound extends RuntimeException {
    public UserNameNotFound(String message){
        super(message );
    }
}
