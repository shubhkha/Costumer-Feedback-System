package com.example.feedbackapp.controller;

import com.example.feedbackapp.entity.User;
import com.example.feedbackapp.service.FeedbackService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    // show feedback page
    @GetMapping("/feedback")
    public String feedbackPage(HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }
        System.out.println(user);
        model.addAttribute("feedbackList", feedbackService.getUserFeedback(user));

        return "feedback";
    }

    // save feedback
    @PostMapping("/feedback/save")
    public String saveFeedback(@RequestParam String content,
                               HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        feedbackService.saveFeedback(content, user);

        return "redirect:/feedback";
    }

    // delete feedback
    @GetMapping("/feedback/delete/{id}")
    public String deleteFeedback(@PathVariable Long id) {

        feedbackService.deleteFeedback(id);

        return "redirect:/feedback";
    }
}