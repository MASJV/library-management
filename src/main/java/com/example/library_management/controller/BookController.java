package com.example.library_management.controller;

import com.example.library_management.model.Book;
import com.example.library_management.model.dto.CreateBookRequestDto;
import com.example.library_management.model.dto.UpdateBookRequestDto;
import com.example.library_management.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/book")
@RequiredArgsConstructor

public class BookController {
    private final BookService bookService; // without final bookservice null error(dependency injection)

    @PostMapping
    public ResponseEntity<Book> create(@RequestBody CreateBookRequestDto createBookRequestDto) {
        return ResponseEntity.ok(bookService.create(createBookRequestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> get(@PathVariable("id") Long id) {
        return ResponseEntity.ok(bookService.get(id));
    }
    //getALl

    @PatchMapping("/{id}")
    public ResponseEntity<Book> update(@PathVariable Long id, @RequestBody UpdateBookRequestDto updateBookRequestDto) {
        return ResponseEntity.ok(bookService.update(id, updateBookRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") Long id) {
        bookService.delete(id);
        return ResponseEntity.ok("Successfully deleted book with id:" + id);
    }
}
