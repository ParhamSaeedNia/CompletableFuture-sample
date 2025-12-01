package com.example.service;

import com.example.model.User;

public class CreditRatingService {
    
    public static Double getCreditRating(User user) {
        // Simulate a remote API call
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Return mock credit rating
        return 750.0;
    }
}

