package com.broker.broker_auth_service.DTO;


import lombok.Data;

@Data
public class LoginRequest {

    private String username;
    private String password;

}
