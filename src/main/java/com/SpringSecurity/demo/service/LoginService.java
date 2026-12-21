package com.SpringSecurity.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.SpringSecurity.demo.dto.LoginRequest;


@Service
public class LoginService {

    @Autowired
    private AuthenticationManager authenticationManager;

    public String login(LoginRequest request) {

        Authentication authentication =
                authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                    )
                );

        if (authentication.isAuthenticated()) {
            return "Login successful";
        }

        return "Login failed";
    }
}