package com.example.feiyi.test;

import com.example.feiyi.service.AuthService;
import com.example.feiyi.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AuthTest implements CommandLineRunner {
    @Autowired
    private AuthService authService;
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Testing AuthService...");
        
        // Test with admin user
        User adminUser = authService.authenticate("admin", "123456");
        System.out.println("Admin user authentication: " + (adminUser != null ? "SUCCESS" : "FAILED"));
        
        // Test with user user
        User normalUser = authService.authenticate("user", "123456");
        System.out.println("Normal user authentication: " + (normalUser != null ? "SUCCESS" : "FAILED"));
        
        // Test with wrong password
        User wrongPasswordUser = authService.authenticate("admin", "wrongpassword");
        System.out.println("Wrong password authentication: " + (wrongPasswordUser != null ? "SUCCESS" : "FAILED"));
        
        // Test with non-existent user
        User nonExistentUser = authService.authenticate("nonexistent", "123456");
        System.out.println("Non-existent user authentication: " + (nonExistentUser != null ? "SUCCESS" : "FAILED"));
    }
}