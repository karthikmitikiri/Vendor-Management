package com.SpringSecurity.demo.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.SpringSecurity.demo.dto.CustomerRegistrationRequest;
import com.SpringSecurity.demo.entity.Customer;
import com.SpringSecurity.demo.entity.UserRole;
import com.SpringSecurity.demo.entity.Users;
import com.SpringSecurity.demo.repository.CustomerRepo;
import com.SpringSecurity.demo.repository.UserRepo;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final UserRepo userRepo;
    private final CustomerRepo customerRepo;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public String registerCustomer(CustomerRegistrationRequest request) {

        if (userRepo.existsByUserName(request.getUserName())) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepo.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Users user = new Users();

        user.setUserName(request.getUserName());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setRole(UserRole.CUSTOMER);
        user.setEnabled(true);

        Users savedUser = userRepo.save(user);

        Customer customer = new Customer();

        customer.setUser(savedUser);
        customer.setFullName(request.getFullName());
        customer.setPhone(request.getPhone());
        customer.setAddress(request.getAddress());

        customerRepo.save(customer);

        return "Customer registered successfully";
    }
}
