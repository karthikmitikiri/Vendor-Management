package com.SpringSecurity.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.SpringSecurity.demo.service.CustomerRegistrationRequest;
import com.SpringSecurity.demo.service.CustomerService;
import com.SpringSecurity.demo.service.LoginRequest;
import com.SpringSecurity.demo.service.LoginService;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;
    private final LoginService loginService;

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestBody CustomerRegistrationRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(customerService.registerCustomer(request));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestBody LoginRequest request) {

        return ResponseEntity.ok(loginService.login(request));
    }
}