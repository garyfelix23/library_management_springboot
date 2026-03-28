package com.revature.LibraryManagement.repository;

import com.revature.LibraryManagement.entities.IssueRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IssueRepository extends JpaRepository<IssueRecord, Long> {

}
