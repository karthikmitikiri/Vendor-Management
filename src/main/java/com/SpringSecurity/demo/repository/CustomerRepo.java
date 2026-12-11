package com.SpringSecurity.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SpringSecurity.demo.entity.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Long> {
}
