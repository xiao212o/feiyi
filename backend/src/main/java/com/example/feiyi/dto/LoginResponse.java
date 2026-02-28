package com.example.feiyi.dto;

import com.example.feiyi.entity.User;
import lombok.Data;

@Data
public class LoginResponse {
    private boolean success;
    private String message;
    private String token;
    private User user;
}