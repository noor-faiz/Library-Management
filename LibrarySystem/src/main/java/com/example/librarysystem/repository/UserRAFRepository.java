package com.example.librarysystem.repository;

import com.example.librarysystem.model.User;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

@Repository
public class UserRAFRepository {
    private final String FILE_PATH = "users.dat";

    public UserRAFRepository() {
        try { new File(FILE_PATH).createNewFile(); } catch (IOException e) { e.printStackTrace(); }
    }

    public void save(User user) {
        try (RandomAccessFile raf = new RandomAccessFile(FILE_PATH, "rw")) {
            raf.seek(raf.length());
            raf.writeBytes(user.toRAFString() + "\n");
        } catch (IOException e) { e.printStackTrace(); }
    }

    public User findByUsername(String username) {
        try (RandomAccessFile raf = new RandomAccessFile(FILE_PATH, "r")) {
            String line;
            while ((line = raf.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 2 && parts[0].equals(username)) {
                    return new User(parts[0], parts[1]);
                }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return null; // User not found
    }
}