package com.example.feedbackapp.controller;

import com.example.feedbackapp.entity.User;
import com.example.feedbackapp.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    // show login page
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // show register page
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // handle register
    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, Model model) {

        User savedUser = userService.register(user);

        if (savedUser == null) {
            model.addAttribute("error", "Username already exists");
            return "register";
        }

        return "login";
    }

    // handle login
    @PostMapping("/login")
    public String loginUser(@RequestParam String username,
                            @RequestParam String password,
                            HttpSession session,
                            Model model) {

        User user = userService.login(username, password);

        if (user == null) {
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }

        session.setAttribute("user", user);

        if ("ADMIN".equals(user.getRole())) {
            return "redirect:/admin/dashboard";
        }

        return "redirect:/feedback";
    }

    // logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "login";
    }
}