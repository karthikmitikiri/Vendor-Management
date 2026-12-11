package com.SpringSecurity.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SpringSecurity.demo.entity.Users;
import java.util.List;


public interface UserRepo extends JpaRepository<Users, Integer> {
	Users findByUserName(String userName);

	List<Users> findAllByRole(String userRole);
	
	boolean existsByUserName(String userName);

    boolean existsByEmail(String email);
}
