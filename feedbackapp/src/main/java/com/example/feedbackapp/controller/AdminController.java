package com.example.feedbackapp.controller;

import com.example.feedbackapp.entity.Feedback;
import com.example.feedbackapp.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private FeedbackService feedbackService;

    // dashboard
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("feedbackList", feedbackService.getAllFeedback());

        return "adminDashboard";
    }
    
    @GetMapping("/edit/{id}")
    public String editFeedback(@PathVariable Long id, Model model) {

        model.addAttribute("feedback", feedbackService.getAllFeedback()
                .stream()
                .filter(f -> f.getId().equals(id))
                .findFirst()
                .orElse(null));

        return "editFeedback";
    }
    
    @PostMapping("/update")
    public String updateFeedback(@RequestParam Long id,
                                 @RequestParam String content) {

        Feedback fb = feedbackService.getAllFeedback()
                .stream()
                .filter(f -> f.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (fb != null) {
            fb.setContent(content);
            feedbackService.saveFeedback(content, fb.getUser());
        }

        return "redirect:/admin/dashboard";
    }

    // delete
    @GetMapping("/delete/{id}")
    public String deleteFeedback(@PathVariable Long id) {

        feedbackService.deleteFeedback(id);

        return "redirect:/admin/dashboard";
    }
}