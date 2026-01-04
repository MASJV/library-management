package com.example.library_management.exception;

public class AuthorNotFoundException extends RuntimeException{
//    public AuthorNotFoundException(String message, Throwable reason) {
//        super(message, reason);
//    }
//
//    public AuthorNotFoundException(String message) {
//        super(message);
//    }

    public AuthorNotFoundException(Long id) {
        super("Author not found with id: " + id);
    }
}
