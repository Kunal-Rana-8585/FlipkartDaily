package com.appnivi.flipkartdaily.exception;

public class ItemNotFoundException extends RuntimeException {
    
    public ItemNotFoundException(String message) {
        super(message);
    }

    public ItemNotFoundException(String brand, String category) {
        super("Item not found: " + brand + ", " + category);
    }
}

