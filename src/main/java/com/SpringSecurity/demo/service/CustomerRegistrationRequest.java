package com.SpringSecurity.demo.service;

import lombok.Data;

@Data
public class CustomerRegistrationRequest {
	private String userName;
    private String password;
    private String email;
    private String fullName;
    private String phone;
    private String address;
}
