package com.example.library_management.service;

import com.example.library_management.exception.AuthorNotFoundException;
import com.example.library_management.model.Author;
import com.example.library_management.model.dto.CreateAuthorRequestDto;
import com.example.library_management.model.dto.UpdateAuthorRequestDto;
import com.example.library_management.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;

@Service
@RequiredArgsConstructor // reason once again?
public class AuthorService {
    private final AuthorRepository authorRepository;

    public Author create(CreateAuthorRequestDto createAuthorRequestDto) {
        final Author input = Author.builder()
                .name(createAuthorRequestDto.getName())
                .books(new HashSet<>())
                .build();
        final Author output = authorRepository.save(input);
        return output;
    }

    public Author get(Long id) {
        return authorRepository.findById(id).orElseThrow(() -> new AuthorNotFoundException(id));
    }

    public Author update(Long id, UpdateAuthorRequestDto updateAuthorRequestDto) {
        final Author author = authorRepository.findById(id).orElseThrow(() -> new AuthorNotFoundException(id));
        author.setName(updateAuthorRequestDto.getName());
        return authorRepository.save(author);
    }

    public void delete(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new AuthorNotFoundException(id));
        authorRepository.delete(author);
    }
}
