package com.example.feedbackapp.repository;

import com.example.feedbackapp.entity.Feedback;
import com.example.feedbackapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    // get feedback by user
    List<Feedback> findByUser(User user);
}