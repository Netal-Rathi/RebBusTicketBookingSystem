package com.example.RebBusBookingSystem.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Login {
    @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;
    private String userName ;
    private String password ;
    private String email ;
    private String role ;


}
