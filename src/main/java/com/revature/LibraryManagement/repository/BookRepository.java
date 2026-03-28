package com.revature.LibraryManagement.repository;

import com.revature.LibraryManagement.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {

}
