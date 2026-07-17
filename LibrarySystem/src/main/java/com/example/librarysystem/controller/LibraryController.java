package com.example.librarysystem.controller;

import com.example.librarysystem.model.Book;
import com.example.librarysystem.service.LibraryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class LibraryController {
    @Autowired private LibraryService service;

    private boolean isAuthenticated(HttpSession session) {
        return session.getAttribute("user") != null;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {
        if (!isAuthenticated(session)) return "redirect:/";

        List<Book> books = service.getAllBooks();
        model.addAttribute("books", books);
        model.addAttribute("totalBooks", service.getTotalBookCount());
        model.addAttribute("username", session.getAttribute("user"));
        return "dashboard";
    }

    @PostMapping("/add")
    public String addBook(@ModelAttribute Book book, HttpSession session) {
        if (!isAuthenticated(session)) return "redirect:/";
        service.addBook(book);
        return "redirect:/dashboard";
    }

    @GetMapping("/search")
    public String search(@RequestParam int id, Model model, HttpSession session) {
        if (!isAuthenticated(session)) return "redirect:/";

        Book result = service.binarySearchById(service.getAllBooks(), id);
        model.addAttribute("books", result != null ? List.of(result) : service.getAllBooks());
        model.addAttribute("totalBooks", service.getTotalBookCount());
        model.addAttribute("username", session.getAttribute("user"));
        if (result == null) model.addAttribute("error", "Book with ID " + id + " not found.");

        return "dashboard";
    }

    @GetMapping("/sort/{type}")
    public String sort(@PathVariable String type, Model model, HttpSession session) {
        if (!isAuthenticated(session)) return "redirect:/";

        List<Book> books = service.getAllBooks();
        if ("selection".equals(type)) service.selectionSortById(books);
        else if ("merge".equals(type)) service.mergeSortById(books);

        model.addAttribute("books", books);
        model.addAttribute("totalBooks", service.getTotalBookCount());
        model.addAttribute("username", session.getAttribute("user"));
        return "dashboard";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id, HttpSession session) {
        if (!isAuthenticated(session)) return "redirect:/";
        service.removeBook(id);
        return "redirect:/dashboard";
    }
}