package com.example.library_management.model.dto;

import lombok.Data;

@Data
public class UpdateBookRequestDto {
    private String isbn;
    private String name;
}
