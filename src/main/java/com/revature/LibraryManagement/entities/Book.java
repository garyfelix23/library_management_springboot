package com.revature.LibraryManagement.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    private String name;
    @Column
    private String author;
    @Column
    private Boolean available;

    @PrePersist
    public void setDefaultAvailability() {
        if (available == null) {
            available = true;
        }
    }
}
