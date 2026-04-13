package com.example.feedbackapp.service;

import com.example.feedbackapp.entity.Feedback;
import com.example.feedbackapp.entity.User;
import com.example.feedbackapp.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    // Save feedback
    public Feedback saveFeedback(String content, User user) {

        Feedback feedback = new Feedback();
        feedback.setContent(content);
        feedback.setCreatedAt(LocalDateTime.now());
        feedback.setUser(user);

        return feedbackRepository.save(feedback);
    }

    // Get feedback of user
    public List<Feedback> getUserFeedback(User user) {
        return feedbackRepository.findByUser(user);
    }

    // Get all feedback (for admin)
    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    // Delete feedback
    public void deleteFeedback(Long id) {
        feedbackRepository.deleteById(id);
    }
}