package com.SpringSecurity.demo.dto;

import lombok.Data;

@Data
public class CreateVendorRequest {
    private String username;
    private String password;
    private String email;
    private String businessName;
    private String phone;
    private String address;
}
