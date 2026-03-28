package com.revature.LibraryManagement.repository;

import com.revature.LibraryManagement.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
