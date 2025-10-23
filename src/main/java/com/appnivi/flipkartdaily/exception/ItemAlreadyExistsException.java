package com.appnivi.flipkartdaily.exception;

public class ItemAlreadyExistsException extends RuntimeException {
    
    public ItemAlreadyExistsException(String message) {
        super(message);
    }

    public ItemAlreadyExistsException(String brand, String category) {
        super("Item already exists: " + brand + ", " + category);
    }
}

