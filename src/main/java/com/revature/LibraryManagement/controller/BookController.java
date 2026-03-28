package com.revature.LibraryManagement.controller;

import com.revature.LibraryManagement.entities.Book;
import com.revature.LibraryManagement.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    private BookService bookService;

    @Autowired
    public void setBookService(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    @GetMapping
    public List<Book> getAllBooks(){
        return bookService.getAllBooks();
    }

    @DeleteMapping("{id}")
    public String deleteBookById(@PathVariable Long id){
        bookService.deleteBook(id);
        return "Book has been deleted";
    }
}
