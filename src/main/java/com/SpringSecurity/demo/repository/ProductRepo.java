package com.SpringSecurity.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SpringSecurity.demo.entity.Product;

public interface ProductRepo extends JpaRepository<Product, Long> {

    List<Product> findByActiveTrue();

    List<Product> findByActiveTrueAndNameContainingIgnoreCase(String name);

    Optional<Product> findByIdAndActiveTrue(Long id);
    
    List<Product> findByVendorId(Long vendorId);

    Optional<Product> findByIdAndVendorId(Long productId, Long vendorId);

}
