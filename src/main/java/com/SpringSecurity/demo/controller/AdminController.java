package com.SpringSecurity.demo.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SpringSecurity.demo.entity.Customer;
import com.SpringSecurity.demo.entity.Product;
import com.SpringSecurity.demo.entity.Vendor;
import com.SpringSecurity.demo.service.AdminService;
import com.SpringSecurity.demo.service.CreateAdminRequest;
import com.SpringSecurity.demo.service.CreateVendorRequest;
import com.SpringSecurity.demo.service.UpdateVendorRequest;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;
    
    // CREATE ADMIN
    @PostMapping("/admins")
    public String createAdmin(@RequestBody CreateAdminRequest request) {
        return adminService.createAdmin(request);
    }

    // CREATE VENDOR

    @PostMapping("/vendors")
    public ResponseEntity<String> createVendor(
            @RequestBody CreateVendorRequest request) {

        return ResponseEntity.ok(
                adminService.createVendor(request));
    }

    // VIEW VENDORS

    @GetMapping("/vendors")
    public ResponseEntity<List<Vendor>> getAllVendors() {

        return ResponseEntity.ok(
                adminService.getAllVendors());
    }

    // UPDATE VENDOR

    @PutMapping("/vendors/{id}")
    public ResponseEntity<String> updateVendor(
            @PathVariable Long id,
            @RequestBody UpdateVendorRequest request) {

        return ResponseEntity.ok(
                adminService.updateVendor(id, request));
    }

    // DEACTIVATE VENDOR

    @PatchMapping("/vendors/{id}/deactivate")
    public ResponseEntity<String> deactivateVendor(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                adminService.deactivateVendor(id));
    }

    // VIEW CUSTOMERS

    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getAllCustomers() {

        return ResponseEntity.ok(
                adminService.getAllCustomers());
    }

    // VIEW ALL PRODUCTS

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {

        return ResponseEntity.ok(
                adminService.getAllProducts());
    }
}