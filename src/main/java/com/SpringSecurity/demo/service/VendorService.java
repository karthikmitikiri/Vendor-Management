package com.SpringSecurity.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.SpringSecurity.demo.dto.ProductRequest;
import com.SpringSecurity.demo.entity.Product;
import com.SpringSecurity.demo.entity.Vendor;
import com.SpringSecurity.demo.repository.ProductRepo;
import com.SpringSecurity.demo.repository.VendorRepo;

import org.springframework.security.core.Authentication;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VendorService {

    private final VendorRepo vendorRepo;
    private final ProductRepo productRepo;

    // GET LOGGED-IN VENDOR

    private Vendor getLoggedInVendor(Authentication authentication) {

        return vendorRepo
                .findByUserUserName(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("Vendor not found"));
    }

    // ADD PRODUCT

    public String addProduct(ProductRequest request,
                             Authentication authentication) {

        Vendor vendor = getLoggedInVendor(authentication);

        Product product = new Product();

        product.setVendor(vendor);
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setImageUrl(request.getImageUrl());
        product.setActive(true);

        productRepo.save(product);

        return "Product added successfully";
    }

    // VIEW OWN PRODUCTS

    public List<ProductResponse> getMyProducts(
            Authentication authentication) {

        Vendor vendor = getLoggedInVendor(authentication);

        return productRepo.findByVendorId(vendor.getId())
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // UPDATE OWN PRODUCT

    @Transactional
    public String updateProduct(Long productId,
                                ProductRequest request,
                                Authentication authentication) {

        Vendor vendor = getLoggedInVendor(authentication);

        Product product = productRepo
                .findByIdAndVendorId(productId, vendor.getId())
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setImageUrl(request.getImageUrl());

        productRepo.save(product);

        return "Product updated successfully";
    }

    // DELETE OWN PRODUCT

    @Transactional
    public String deleteProduct(Long productId,
                                Authentication authentication) {

        Vendor vendor = getLoggedInVendor(authentication);

        Product product = productRepo
                .findByIdAndVendorId(productId, vendor.getId())
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        // Soft delete
        product.setActive(false);

        productRepo.save(product);

        return "Product deleted successfully";
    }

    // CONVERT ENTITY TO DTO

    private ProductResponse convertToDTO(Product product) {

        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .imageUrl(product.getImageUrl())
                .vendorName(product.getVendor().getBusinessName())
                .build();
    }
}
