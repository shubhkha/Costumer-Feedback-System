package com.example.feedbackapp.service;

import com.example.feedbackapp.entity.User;
import com.example.feedbackapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Register user
    public User register(User user) {

        // check if username already exists
        User existingUser = userRepository.findByUsername(user.getUsername());

        if (existingUser != null) {
            return null; // username taken
        }

        // set default role
        user.setRole("USER");

        return userRepository.save(user);
    }

    // Login user
    public User login(String username, String password) {

        User user = userRepository.findByUsername(username);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }
}