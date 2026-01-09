package com.example.library_management.service;

import com.example.library_management.exception.PublisherNotFoundException;
import com.example.library_management.model.Publisher;
import com.example.library_management.model.dto.CreatePublisherRequestDto;
import com.example.library_management.model.dto.UpdatePublisherRequestDto;
import com.example.library_management.repository.PublisherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PublisherService {
    private final PublisherRepository publisherRepository;

    public Publisher create(CreatePublisherRequestDto createPublisherRequestDto) {
        final Publisher input = Publisher.builder()
                .name(createPublisherRequestDto.getName())
                .books(new HashSet<>())
                .build();
        final Publisher output = publisherRepository.save(input);
        return output;
    }

    public Publisher get(Long id) {// long/Long
       return publisherRepository.findById(id).orElseThrow(() -> new PublisherNotFoundException(id));
    }

    public List<Publisher> getAll() {
        return publisherRepository.findAll();
    }

    public Publisher update(Long id, UpdatePublisherRequestDto updatePublisherRequestDto) {
       final Publisher publisher = publisherRepository.findById(id).orElseThrow(() -> new PublisherNotFoundException(id));
       publisher.setName(updatePublisherRequestDto.getName());
       return publisherRepository.save(publisher);
    }

    public void delete(Long id) {
        Publisher publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new PublisherNotFoundException(id));
        publisherRepository.delete(publisher);
    }

}
