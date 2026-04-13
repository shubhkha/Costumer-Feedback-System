package com.example.feedbackapp.repository;

import com.example.feedbackapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    // custom method for login
    User findByUsername(String username);
}