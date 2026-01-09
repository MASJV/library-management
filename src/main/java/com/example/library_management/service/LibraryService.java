package com.example.library_management.service;

import com.example.library_management.exception.LibraryNotFoundException;
import com.example.library_management.model.Library;
import com.example.library_management.model.dto.CreateLibraryRequestDto;
import com.example.library_management.model.dto.UpdateLibraryRequestDto;
import com.example.library_management.repository.LibraryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LibraryService {
    private final LibraryRepository libraryRepository;

    public Library create(CreateLibraryRequestDto createLibraryRequestDto) {
        final Library input = Library.builder()
                .name(createLibraryRequestDto.getName())
                .address(createLibraryRequestDto.getAddress())
                .build();
        final Library output = libraryRepository.save(input);
        return output;
    }

    public Library get(Long id) {
        return libraryRepository.getById(id);
    }

    public Library update(Long id, UpdateLibraryRequestDto updateLibraryRequestDto) {
        final Library library = libraryRepository.findById(id).orElseThrow(() -> new LibraryNotFoundException(id));
        library.setName(updateLibraryRequestDto.getName());
        library.setAddress(updateLibraryRequestDto.getAddress());

        return libraryRepository.save(library);
    }

    public void delete(Long id) {
        Library library = libraryRepository.findById(id)
                .orElseThrow(() -> new LibraryNotFoundException(id));
        libraryRepository.delete(library);
    }
}
