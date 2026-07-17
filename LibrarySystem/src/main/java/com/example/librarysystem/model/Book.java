package com.example.librarysystem.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Book {
    private int id; // Algorithms will now focus on this
    private String title;
    private String author;

    public String toRAFString() {
        return id + "|" + title + "|" + author;
    }
}