package com.example.library_management.exception;

public class LibraryNotFoundException extends RuntimeException{
    public LibraryNotFoundException(Long id) {
        super("Library not found with id:" + id);
    }
}
