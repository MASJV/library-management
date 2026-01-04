package com.example.library_management.repository;

import com.example.library_management.model.Author;
import com.example.library_management.model.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    @Query("Select a FROM Author a WHERE a.name = :name")
    Author findByName(@Param("name") String name);
}
