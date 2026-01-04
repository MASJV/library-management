package com.example.library_management;

import com.example.library_management.repository.AuthorRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibraryManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibraryManagementApplication.class, args);
	}

	/**
	 *
	 * set up Flyway migration and write script to migrate the DB (add unique constraint to publisher name column)
	 *
	 *
	 */

}
