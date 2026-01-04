package com.example.library_management.exception;

import com.example.library_management.controller.PublisherController;

public class PublisherNotFoundException extends RuntimeException{
//    public PublisherNotFoundException(String message, Throwable reason) {
//        super(message, reason);
//    }
//
//    public PublisherNotFoundException(String message) {
//        super(message);
//    }
    public PublisherNotFoundException(Long id) {
        super("Publisher not found with id: " + id);
    }
}
