package com.example.RebBusBookingSystem.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Booking {
    @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
   private  Integer bookingId ;
    @ManyToOne
            @JoinColumn(name ="user_id")
    private  User user ;
    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL)
    private  List<Passanger> passangerList ;
    private  Integer noOfSeats ;
    private  Double totalFair ;
    @ManyToOne
            @JoinColumn(name="bus_id")
    private Bus bus ;

}
