package com.example.library_management.repository;

import com.example.library_management.model.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PublisherRepository extends JpaRepository<Publisher, Long> {

//    @Query("SELECT u FROM User u WHERE u.email = :emailId")
//    Publisher findByEmail(@Param("emailId") String email);

    @Query("Select p FROM Publisher p WHERE p.name = :name")
    Publisher findByName(@Param("name") String name); // not needed as JPA already has one??

}
