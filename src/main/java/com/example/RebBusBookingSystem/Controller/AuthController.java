package com.example.RebBusBookingSystem.Controller;

import com.example.RebBusBookingSystem.Entity.Login;
import com.example.RebBusBookingSystem.Repository.LoginRepository;
import com.example.RebBusBookingSystem.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private  final AuthService authService ;
    @PostMapping("/register")
    public String Register(@RequestBody Login login){
        authService.registerUser(login);
        return "user registered successfully" ;
    }
}
