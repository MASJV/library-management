package com.example.library_management.controller;

import com.example.library_management.model.Publisher;
import com.example.library_management.model.dto.CreatePublisherRequestDto;
import com.example.library_management.model.dto.UpdatePublisherRequestDto;
import com.example.library_management.service.PublisherService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/publisher")
@RequiredArgsConstructor
public class PublisherController {

    private final PublisherService publisherService;

    @PostMapping
    public ResponseEntity<Publisher> create(@RequestBody CreatePublisherRequestDto createPublisherRequestDto) {
        return ResponseEntity.ok(publisherService.create(createPublisherRequestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Publisher> get(@PathVariable("id") Long id) {
        return ResponseEntity.ok(publisherService.get(id));
    }

    @GetMapping
    public ResponseEntity<List<Publisher>> getAll() {
        return ResponseEntity.ok(publisherService.getAll());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Publisher> update(@PathVariable Long id, @RequestBody UpdatePublisherRequestDto updatePublisherRequestDto) {
        return ResponseEntity.ok(publisherService.update(id, updatePublisherRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") Long id) {
        publisherService.delete(id);
        return ResponseEntity.ok("Successfully deleted publisher with id:" + id);
    }


}
