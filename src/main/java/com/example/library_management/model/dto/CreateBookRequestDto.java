package com.example.library_management.model.dto;

import lombok.Data;

import java.util.Set;

@Data
public class CreateBookRequestDto {
    private String isbn;
    private String name;
    private Long publisherId;
    private Set<Long> authorIds;
    private Set<Long> libraryIds;
}
