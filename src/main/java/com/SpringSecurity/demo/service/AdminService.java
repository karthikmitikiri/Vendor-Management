package com.SpringSecurity.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.SpringSecurity.demo.dto.CreateAdminRequest;
import com.SpringSecurity.demo.dto.CreateVendorRequest;
import com.SpringSecurity.demo.dto.UpdateVendorRequest;
import com.SpringSecurity.demo.entity.Customer;
import com.SpringSecurity.demo.entity.Product;
import com.SpringSecurity.demo.entity.UserRole;
import com.SpringSecurity.demo.entity.Users;
import com.SpringSecurity.demo.entity.Vendor;
import com.SpringSecurity.demo.repository.CustomerRepo;
import com.SpringSecurity.demo.repository.ProductRepo;
import com.SpringSecurity.demo.repository.UserRepo;
import com.SpringSecurity.demo.repository.VendorRepo;

import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {
	
	
    private final UserRepo userRepo;
    private final VendorRepo vendorRepo;
    private final CustomerRepo customerRepo;
    private final ProductRepo productRepo;
    private final PasswordEncoder passwordEncoder;
    private final MailSenderService mailSender;
    
    // CREATE ADMIN

    @Transactional
    public String createAdmin(CreateAdminRequest request) {

        if (userRepo.existsByUserName(request.getUserName())) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepo.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Users admin = new Users();

        admin.setUserName(request.getUserName());
        admin.setPassword(passwordEncoder.encode(request.getPassword()));
        admin.setEmail(request.getEmail());
        admin.setRole(UserRole.ADMIN);
        admin.setEnabled(true);

        userRepo.save(admin);
        mailSender.registerMail(admin);
        

        return "Admin created successfully";
    }

    // CREATE VENDOR

    @Transactional
    public String createVendor(CreateVendorRequest request) {

        if (userRepo.existsByUserName(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepo.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Users user = new Users();

        user.setUserName(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setRole(UserRole.VENDOR);
        user.setEnabled(true);

        Users savedUser = userRepo.save(user);

        Vendor vendor = new Vendor();

        vendor.setUser(savedUser);
        vendor.setBusinessName(request.getBusinessName());
        vendor.setPhone(request.getPhone());
        vendor.setAddress(request.getAddress());

        vendorRepo.save(vendor);
        mailSender.registerMail(savedUser);

        return "Vendor created successfully";
    }

    // VIEW ALL VENDORS

    public List<Vendor> getAllVendors() {
        return vendorRepo.findAll();
    }

    // UPDATE VENDOR

    @Transactional
    public String updateVendor(Long vendorId,
                              UpdateVendorRequest request) {

        Vendor vendor = vendorRepo.findById(vendorId)
                .orElseThrow(() ->
                        new RuntimeException("Vendor not found"));

        vendor.setBusinessName(request.getBusinessName());
        vendor.setPhone(request.getPhone());
        vendor.setAddress(request.getAddress());

        vendorRepo.save(vendor);

        return "Vendor updated successfully";
    }

    // DEACTIVATE VENDOR

    @Transactional
    public String deactivateVendor(Long vendorId) {

        Vendor vendor = vendorRepo.findById(vendorId)
                .orElseThrow(() ->
                        new RuntimeException("Vendor not found"));

        Users user = vendor.getUser();

        user.setEnabled(false);

        userRepo.save(user);

        return "Vendor deactivated successfully";
    }

    // VIEW REGISTERED CUSTOMERS

    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    // VIEW ALL PRODUCTS

    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }
}
