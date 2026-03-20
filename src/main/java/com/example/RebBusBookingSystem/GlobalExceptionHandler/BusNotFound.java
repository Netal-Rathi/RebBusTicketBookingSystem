package com.example.RebBusBookingSystem.GlobalExceptionHandler;

public class BusNotFound extends Exception{
    public BusNotFound(String message ){
        super(message);
    }

}
