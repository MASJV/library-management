package com.example.library_management.controller;

import com.example.library_management.model.Author;
import com.example.library_management.model.dto.CreateAuthorRequestDto;
import com.example.library_management.model.dto.UpdateAuthorRequestDto;
import com.example.library_management.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/author")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping
    public ResponseEntity<Author> create(@RequestBody CreateAuthorRequestDto createAuthorRequestDto) {
        return ResponseEntity.ok(authorService.create(createAuthorRequestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Author> get(@PathVariable("id") Long id) {
        return ResponseEntity.ok(authorService.get(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Author> update(@PathVariable Long id, @RequestBody UpdateAuthorRequestDto updateAuthorRequestDto) {
        return ResponseEntity.ok(authorService.update(id, updateAuthorRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") Long id) {
        authorService.delete(id);
        return ResponseEntity.ok("Successfully deleted author with id:" + id);
    }
}
