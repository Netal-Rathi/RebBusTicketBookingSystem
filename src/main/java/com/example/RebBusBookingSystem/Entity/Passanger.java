package com.example.RebBusBookingSystem.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Passanger {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Integer passengerId ;
    @ManyToOne
    @JoinColumn(name = "booking_id")
    @JsonIgnore
    private Booking booking ;
    private String name ;

    @ManyToOne
            @JoinColumn(name ="user_id")
    @JsonIgnore
    private User user ;
   private Integer busSeatNo ;

    @ManyToOne
    @JoinColumn(name = "bus_id")
    private Bus bus ;

}
