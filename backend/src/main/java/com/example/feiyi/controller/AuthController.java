package com.example.feiyi.controller;

import com.example.feiyi.dto.LoginRequest;
import com.example.feiyi.dto.LoginResponse;
import com.example.feiyi.entity.User;
import com.example.feiyi.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;
    
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        LoginResponse response = new LoginResponse();
        
        User user = authService.authenticate(request.getUsername(), request.getPassword());
        if (user != null) {
            String token = authService.generateToken(user);
            response.setSuccess(true);
            response.setMessage("登录成功");
            response.setToken(token);
            response.setUser(user);
        } else {
            response.setSuccess(false);
            response.setMessage("用户名或密码错误");
        }
        
        return response;
    }
}