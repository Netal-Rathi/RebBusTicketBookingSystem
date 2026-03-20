package com.example.RebBusBookingSystem.security;

import com.example.RebBusBookingSystem.Entity.Login;
import com.example.RebBusBookingSystem.GlobalExceptionHandler.UserNameNotFound;
import com.example.RebBusBookingSystem.Repository.LoginRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginDetailService  implements UserDetailsService {

    private final LoginRepository loginrepo ;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println(username);
        Login login = loginrepo.findByUserName(username).orElseThrow(()-> new UserNameNotFound("user not found "));

       return org.springframework.security.core.userdetails.User.
               builder()
               .username(login.getUserName())
        .password(login.getPassword())
        .roles( login.getRole())
               .build();

    }
}
