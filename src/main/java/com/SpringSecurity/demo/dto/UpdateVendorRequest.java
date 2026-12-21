package com.SpringSecurity.demo.dto;

import lombok.Data;

@Data
public class UpdateVendorRequest {
    private String businessName;
    private String phone;
    private String address;
}
