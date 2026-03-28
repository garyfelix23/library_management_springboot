package com.revature.LibraryManagement.service;

import com.revature.LibraryManagement.entities.Book;
import com.revature.LibraryManagement.entities.IssueRecord;
import com.revature.LibraryManagement.entities.User;
import com.revature.LibraryManagement.repository.BookRepository;
import com.revature.LibraryManagement.repository.IssueRepository;
import com.revature.LibraryManagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class IssueService {
    private BookRepository bookRepository;
    private UserRepository userRepository;
    private IssueRepository issueRepository;

    @Autowired
    public void setBookRepository(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Autowired
    public void setUserRepository(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Autowired
    public void setIssueRepository(IssueRepository issueRepository) {
        this.issueRepository = issueRepository;
    }

    public IssueRecord issueBook(Long bookId, Long userId){
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("Book Not Found"));

        if(!book.getAvailable()){
            throw new RuntimeException("Book is not available");
        }

        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User Not Found"));

        book.setAvailable(false);

        IssueRecord record = new IssueRecord();
        record.setBook(book);
        record.setUser(user);
        record.setIssueDate(LocalDate.now());

        return issueRepository.save(record);
    }

    public IssueRecord returnBook(Long issueId){
        IssueRecord record = issueRepository.findById(issueId).orElseThrow(() -> new RuntimeException("Record Not Found"));

        Book book = record.getBook();
        book.setAvailable(true);

        record.setReturnDate(LocalDate.now());

        return issueRepository.save(record);
    }
}
