package com.example.RebBusBookingSystem.Service;

import com.example.RebBusBookingSystem.Entity.Login;
import com.example.RebBusBookingSystem.Entity.User;
import com.example.RebBusBookingSystem.Repository.LoginRepository;
import com.example.RebBusBookingSystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final LoginRepository loginrepo;
    private final UserRepository userRepo ;
    private final PasswordEncoder pe;
    public void registerUser(Login login){
        login.setPassword(pe.encode(login.getPassword()));
        loginrepo.save(login);
        if(login.getRole().equalsIgnoreCase("user")){
            User user = new User();
            user.setLogin(login);
            userRepo.save(user) ;
        }

    }
}
