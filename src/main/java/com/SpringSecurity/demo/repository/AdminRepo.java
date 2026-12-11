package com.SpringSecurity.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SpringSecurity.demo.entity.Users;

public interface AdminRepo extends JpaRepository<Users, Integer>{

}
