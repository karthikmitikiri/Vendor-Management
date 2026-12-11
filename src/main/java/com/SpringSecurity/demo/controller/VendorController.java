package com.SpringSecurity.demo.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import com.SpringSecurity.demo.service.ProductRequest;
import com.SpringSecurity.demo.service.ProductResponse;
import com.SpringSecurity.demo.service.VendorService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import java.util.List;

@RestController
@RequestMapping("/api/vendor/products")
@RequiredArgsConstructor
public class VendorController {

    private final VendorService vendorService;

    // ADD PRODUCT

    @PostMapping
    public ResponseEntity<String> addProduct(
            @RequestBody ProductRequest request,
            Authentication authentication) {

        return ResponseEntity.ok(
                vendorService.addProduct(request, authentication));
    }

    // VIEW OWN PRODUCTS

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getMyProducts(
            Authentication authentication) {

        return ResponseEntity.ok(
                vendorService.getMyProducts(authentication));
    }

    // UPDATE PRODUCT

    @PutMapping("/{id}")
    public ResponseEntity<String> updateProduct(
            @PathVariable Long id,
            @RequestBody ProductRequest request,
            Authentication authentication) {

        return ResponseEntity.ok(
                vendorService.updateProduct(id, request, authentication));
    }

    // DELETE PRODUCT

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Long id,
            Authentication authentication) {

        return ResponseEntity.ok(
                vendorService.deleteProduct(id, authentication));
    }
}