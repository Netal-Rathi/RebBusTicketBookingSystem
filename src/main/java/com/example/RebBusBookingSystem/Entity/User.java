package com.example.RebBusBookingSystem.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;

import java.util.List;

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId ;
    @OneToOne
    @JoinColumn(name="loginId")
   private Login login;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Booking> booking ;
    @OneToMany(mappedBy = "user")
    List<Passanger> passangerList ;
}
