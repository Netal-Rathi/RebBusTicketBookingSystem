package com.example.RebBusBookingSystem.Controller;

import com.example.RebBusBookingSystem.Dto.ApiResponse;
import com.example.RebBusBookingSystem.Entity.Booking;
import com.example.RebBusBookingSystem.Service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Book;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class BookingController {
    private  final BookingService bookingService;

//    @GetMapping("/view/bookings/{id}")
//    public List<Booking> viewHistoryById(@PathVariable Integer userId){
//        return bookingService.ViewBookingHistory(userId);
//    }

    @PostMapping("/any/changeSeatNo/{bookingId}/{passangerId}/{newSeatNo}")
    public ResponseEntity<ApiResponse<Booking>> changeSeatNo(@PathVariable Integer bookingId ,
                                                             @PathVariable Integer passangerId , @PathVariable Integer newSeatNo){
      Booking booking = bookingService.changeSeat(bookingId , passangerId , newSeatNo);
      return ResponseEntity
              .status(HttpStatus.ACCEPTED)
              .body(ApiResponse.success("seat changed" , booking));
    }
    @PostMapping("/any/cancel/{bookingId}/{userId}")
    public ResponseEntity<ApiResponse<Booking>> cancelBus(@PathVariable Integer bookingId , @PathVariable Integer userId){
                  Booking booking =  bookingService.cancelBooking(bookingId , userId);
    return ResponseEntity
            .status(HttpStatus.ACCEPTED)
            .body(ApiResponse.success("Booking cancelled" , booking));
    }
    @PostMapping("/user/bookseat")
    public ResponseEntity<ApiResponse<Booking>> bookSeat(@RequestBody Booking book){

       int ans =  bookingService.BookSeat(book);
       if(ans==0){
           return ResponseEntity
                   .status(HttpStatus.PARTIAL_CONTENT)
                   .body(ApiResponse.error("No seats available"));
       }else if(ans==1){
           return ResponseEntity
                   .status(HttpStatus.CREATED)
                   .body(ApiResponse.success("Booked all tiockets successfully" , book));

       }else{
           return ResponseEntity
                   .status(HttpStatus.PARTIAL_CONTENT)
                   .body(ApiResponse.success("Seats partially booked", book));
       }


    }
    
}

