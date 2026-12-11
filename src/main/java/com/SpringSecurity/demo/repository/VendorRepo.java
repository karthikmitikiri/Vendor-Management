package com.SpringSecurity.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SpringSecurity.demo.entity.Vendor;

public interface VendorRepo extends JpaRepository<Vendor, Long> {
	Optional<Vendor> findByUserUserName(String username);

}
