package com.example.techEcommerce_backend.exceptions;

public class CartItemNotExistException extends RuntimeException {
    public CartItemNotExistException(String message) {
        super(message);
    }
}
