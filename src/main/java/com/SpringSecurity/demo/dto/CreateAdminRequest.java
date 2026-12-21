package com.SpringSecurity.demo.dto;

import lombok.Data;

@Data
public class CreateAdminRequest {

    private String userName;
    private String password;
    private String email;
}
