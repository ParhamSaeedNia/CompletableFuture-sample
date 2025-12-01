package com.example.service;

import com.example.model.Product;

public class ProductService {
    
    public static Product getProductDetail(String productId) {
        // Simulate a remote API call
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Return mock product data
        return new Product(productId, "Sample Product", 99.99);
    }
}

