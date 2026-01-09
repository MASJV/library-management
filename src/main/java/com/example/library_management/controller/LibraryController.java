package com.example.library_management.controller;

import com.example.library_management.model.Library;
import com.example.library_management.model.dto.CreateLibraryRequestDto;
import com.example.library_management.model.dto.UpdateLibraryRequestDto;
import com.example.library_management.service.LibraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/library")
@RequiredArgsConstructor

public class LibraryController {
    private final LibraryService libraryService;

    @PostMapping
    public ResponseEntity<Library> create(@RequestBody CreateLibraryRequestDto createLibraryRequestDto) {
        return ResponseEntity.ok(libraryService.create(createLibraryRequestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Library> get(@PathVariable("id") Long id) {
        return ResponseEntity.ok(libraryService.get(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Library> update(@PathVariable Long id, @RequestBody UpdateLibraryRequestDto updateLibraryRequestDto) {
        return ResponseEntity.ok(libraryService.update(id, updateLibraryRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") Long id) {
        libraryService.delete(id);
        return ResponseEntity.ok("Successfully deleted library with id:" + id);
    }
}
