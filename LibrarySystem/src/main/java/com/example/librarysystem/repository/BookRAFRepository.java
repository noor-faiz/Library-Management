package com.example.librarysystem.repository;

import com.example.librarysystem.model.Book;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRAFRepository {
    private final String FILE_PATH = "books.dat";

    public BookRAFRepository() {
        try { new File(FILE_PATH).createNewFile(); } catch (IOException e) { e.printStackTrace(); }
    }

    public void save(Book book) {
        try (RandomAccessFile raf = new RandomAccessFile(FILE_PATH, "rw")) {
            raf.seek(raf.length());
            raf.writeBytes(book.toRAFString() + "\n");
        } catch (IOException e) { e.printStackTrace(); }
    }

    public List<Book> findAll() {
        List<Book> books = new ArrayList<>();
        try (RandomAccessFile raf = new RandomAccessFile(FILE_PATH, "r")) {
            String line;
            while ((line = raf.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    books.add(new Book(Integer.parseInt(parts[0]), parts[1], parts[2]));
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return books;
    }

    public void rewriteFile(List<Book> books) {
        try (RandomAccessFile raf = new RandomAccessFile(FILE_PATH, "rw")) {
            raf.setLength(0); // Clear file
            for (Book b : books) {
                raf.writeBytes(b.toRAFString() + "\n");
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
}