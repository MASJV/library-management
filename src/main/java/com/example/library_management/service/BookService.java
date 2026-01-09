package com.example.library_management.service;

import com.example.library_management.exception.BookNotFoundException;
import com.example.library_management.exception.PublisherNotFoundException;
import com.example.library_management.model.Author;
import com.example.library_management.model.Book;
import com.example.library_management.model.Library;
import com.example.library_management.model.Publisher;
import com.example.library_management.model.dto.CreateBookRequestDto;
import com.example.library_management.model.dto.UpdateBookRequestDto;
import com.example.library_management.repository.AuthorRepository;
import com.example.library_management.repository.BookRepository;
import com.example.library_management.repository.LibraryRepository;
import com.example.library_management.repository.PublisherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final PublisherRepository publisherRepository;
    private final AuthorRepository authorRepository;
    private final LibraryRepository libraryRepository;

    public Book create(CreateBookRequestDto createBookRequestDto) {
        Publisher publisher = publisherRepository.findById(createBookRequestDto.getPublisherId())
                .orElseThrow(() -> new PublisherNotFoundException(createBookRequestDto.getPublisherId()));

        Set<Author> authors = new HashSet<>(
                authorRepository.findAllById(createBookRequestDto.getAuthorIds()));

        Set<Library> libraries = new HashSet<>(
                libraryRepository.findAllById(createBookRequestDto.getLibraryIds()));

        final Book input = Book.builder()
                .isbn(createBookRequestDto.getIsbn())
                .name(createBookRequestDto.getName())
                .publisher(publisher)
                .authors(authors)
                .libraries(libraries)
                .build();
        final Book output = bookRepository.save(input);
        return output;
    }

    public Book get(Long id) {
        return bookRepository.getById(id);
    }

    public Book update(Long id, UpdateBookRequestDto updateBookRequestDto) {
        final Book book = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException(id));
        book.setName(updateBookRequestDto.getName());
        book.setIsbn(updateBookRequestDto.getIsbn());

        return bookRepository.save(book);
    }

    public void delete(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        bookRepository.delete(book);
    }
}
