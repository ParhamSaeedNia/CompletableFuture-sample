package com.example.service;

import com.example.model.User;

public class UserService {
    
    public static User getUserDetails(String userId) {
        // Simulate a remote API call
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Return mock user data
        return new User(userId, "John Doe", "john.doe@example.com");
    }
}

