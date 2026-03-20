package com.example.RebBusBookingSystem.GlobalExceptionHandler;

public class SeatNotAvailable extends RuntimeException{
    public SeatNotAvailable(String Message){
        super(Message) ;
    }
}
