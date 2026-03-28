package com.revature.LibraryManagement.controller;

import com.revature.LibraryManagement.entities.IssueRecord;
import com.revature.LibraryManagement.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/issues")
public class IssueController {
    private IssueService issueService;

    @Autowired
    public void setIssueService(IssueService issueService) {
        this.issueService = issueService;
    }

    @PostMapping("/issue")
    public IssueRecord issueBook(@RequestParam Long bookId, @RequestParam Long userId) {
        return issueService.issueBook(bookId, userId);
    }

    @PostMapping("/return")
    public IssueRecord returnIssue(@RequestParam Long issueId) {
        return issueService.returnBook(issueId);
    }
}
