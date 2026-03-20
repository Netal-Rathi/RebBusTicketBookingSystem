package com.example.RebBusBookingSystem.GlobalExceptionHandler;

public class BookingNotFound extends Exception{
    public BookingNotFound(String message ){
        super(message) ;
    }
}
