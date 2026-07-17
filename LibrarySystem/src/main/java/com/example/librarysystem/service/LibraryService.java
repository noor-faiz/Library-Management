package com.example.librarysystem.service;

import com.example.librarysystem.model.Book;
import com.example.librarysystem.repository.BookRAFRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class LibraryService {
    @Autowired private BookRAFRepository repository;

    public List<Book> getAllBooks() { return repository.findAll(); }

    public int getTotalBookCount() { return getAllBooks().size(); }

    public void addBook(Book book) {
        // Simple check to prevent duplicate IDs
        List<Book> all = getAllBooks();
        boolean exists = all.stream().anyMatch(b -> b.getId() == book.getId());
        if (!exists) repository.save(book);
    }

    public void removeBook(int id) {
        List<Book> books = getAllBooks();
        books.removeIf(b -> b.getId() == id);
        repository.rewriteFile(books);
    }

    // --- ALGORITHMS (UPDATED FOR ID) ---

    // Selection Sort by ID
    public List<Book> selectionSortById(List<Book> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            int min_idx = i;
            for (int j = i + 1; j < n; j++) {
                if (list.get(j).getId() < list.get(min_idx).getId()) // Compare ID
                    min_idx = j;
            }
            Book temp = list.get(min_idx);
            list.set(min_idx, list.get(i));
            list.set(i, temp);
        }
        return list;
    }

    // Merge Sort by ID
    public void mergeSortById(List<Book> list) {
        if (list.size() < 2) return;
        int mid = list.size() / 2;
        List<Book> left = new ArrayList<>(list.subList(0, mid));
        List<Book> right = new ArrayList<>(list.subList(mid, list.size()));
        mergeSortById(left);
        mergeSortById(right);
        merge(list, left, right);
    }

    private void merge(List<Book> result, List<Book> left, List<Book> right) {
        int i = 0, j = 0, k = 0;
        while (i < left.size() && j < right.size()) {
            if (left.get(i).getId() <= right.get(j).getId()) { // Compare ID
                result.set(k++, left.get(i++));
            } else {
                result.set(k++, right.get(j++));
            }
        }
        while (i < left.size()) result.set(k++, left.get(i++));
        while (j < right.size()) result.set(k++, right.get(j++));
    }

    // Binary Search by ID (Requires Sorted List)
    public Book binarySearchById(List<Book> list, int id) {
        mergeSortById(list); // Ensure sorted by ID first
        int left = 0, right = list.size() - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int currentId = list.get(mid).getId();

            if (currentId == id) return list.get(mid);
            if (currentId < id) left = mid + 1;
            else right = mid - 1;
        }
        return null;
    }
}