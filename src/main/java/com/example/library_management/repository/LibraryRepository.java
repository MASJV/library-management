package com.example.library_management.repository;

import com.example.library_management.model.Library;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface LibraryRepository extends JpaRepository<Library, Long> {

    @Query("Select l FROM Library l WHERE l.name = :name")
    Library findByName(@Param("name") String name);
}
