package com.SpringSecurity.demo.service;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.SpringSecurity.demo.entity.UserPrincipal;
import com.SpringSecurity.demo.entity.Users;
import com.SpringSecurity.demo.repository.UserRepo;

@Service
public class UserDetailService implements UserDetailsService{
	
	@Autowired
	private UserRepo userRepo;
	

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Users dbuser = userRepo.findByUserName(username);
		
		if(dbuser == null) {
			throw new UsernameNotFoundException("User details not availble for :"+username);
		}
		
		return new UserPrincipal(dbuser);
	}

}
