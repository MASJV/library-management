package com.example.library_management.repository;
import com.example.library_management.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("Select b FROM Book b WHERE b.name = :name")
    Book findByName(@Param("name") String name);
}
