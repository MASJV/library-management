package com.example.library_management.exception;

public class PublisherAlreadyExistsException extends RuntimeException{ // no runtime error?
    public PublisherAlreadyExistsException(String name) {
        super("Publisher already exists with name: " + name);
    }
}
