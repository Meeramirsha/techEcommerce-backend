package com.example.techEcommerce_backend.exceptions;

public class WishNotExistException extends RuntimeException {
    public WishNotExistException(String message) {
        super(message);
    }
}
