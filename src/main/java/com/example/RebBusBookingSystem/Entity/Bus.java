package com.example.RebBusBookingSystem.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer busId;

    private String busName;
    private String busNo;
    private String source;
    private String destination;
    private Double fair;
    private Integer totalSeats;

    @OneToMany(mappedBy = "bus")
    @JsonIgnore
    private List<Booking> bookinglist;

    @OneToMany(mappedBy = "bus")
    @JsonIgnore
    private List<Passanger> passangerList;

    @ElementCollection
    @CollectionTable(name = "bus_booked_seats", joinColumns = @JoinColumn(name = "bus_id"))
    @Column(name = "seat_number")
    private Set<Integer> bookedSeats = new HashSet<>();



    private Integer remaningSeats;





}