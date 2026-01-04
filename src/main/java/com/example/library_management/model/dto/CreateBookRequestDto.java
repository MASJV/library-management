package com.example.library_management.model.dto;

import lombok.Data;

@Data
public class CreateBookRequestDto {
    private String isbn;
    private String name;
}
