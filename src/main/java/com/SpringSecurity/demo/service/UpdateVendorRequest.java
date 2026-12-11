package com.SpringSecurity.demo.service;

import lombok.Data;

@Data
public class UpdateVendorRequest {
    private String businessName;
    private String phone;
    private String address;
}
