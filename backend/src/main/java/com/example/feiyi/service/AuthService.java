package com.example.feiyi.service;

import com.example.feiyi.entity.User;
import com.example.feiyi.mapper.UserMapper;
import com.example.feiyi.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    // 测试密码哈希值生成
    public AuthService() {
        // 生成密码123456的哈希值
        String password = "123456";
        String hashedPassword = passwordEncoder.encode(password);
        System.out.println("Password: " + password);
        System.out.println("Hashed password: " + hashedPassword);
    }
    
    public User authenticate(String username, String password) {
        User user = userMapper.findByUsername(username);
        System.out.println("Login attempt for user: " + username);
        System.out.println("Password: " + password);
        if (user != null) {
            System.out.println("User found: " + user.getUsername());
            System.out.println("Stored password hash: " + user.getPassword());
            System.out.println("Password matches: " + passwordEncoder.matches(password, user.getPassword()));
            if (passwordEncoder.matches(password, user.getPassword())) {
                return user;
            }
        } else {
            System.out.println("User not found: " + username);
        }
        return null;
    }
    
    public String generateToken(User user) {
        return jwtUtil.generateToken(user.getUsername(), user.getRole());
    }
}