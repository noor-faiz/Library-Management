package com.example.librarysystem.service;

import com.example.librarysystem.model.User;
import com.example.librarysystem.repository.UserRAFRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired private UserRAFRepository repository;

    public boolean register(User user) {
        if (repository.findByUsername(user.getUsername()) != null) return false; // Exists
        repository.save(user);
        return true;
    }

    public boolean login(String username, String password) {
        User user = repository.findByUsername(username);
        return user != null && user.getPassword().equals(password);
    }
}