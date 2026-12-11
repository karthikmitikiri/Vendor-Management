package com.SpringSecurity.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SpringSecurity.demo.entity.Product;
import com.SpringSecurity.demo.repository.ProductRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepo productRepository;

    public List<ProductResponse> getAllActiveProducts() {

        return productRepository.findByActiveTrue()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<ProductResponse> searchProducts(String keyword) {

        return productRepository
                .findByActiveTrueAndNameContainingIgnoreCase(keyword)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public ProductResponse getProductDetails(Long id) {

        Product product = productRepository
                .findByIdAndActiveTrue(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        return convertToDTO(product);
    }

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
