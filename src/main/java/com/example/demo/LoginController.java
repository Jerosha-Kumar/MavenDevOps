package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    // Show login page
    @GetMapping("/")
    public String showLoginPage() {
        return "login";
    }

    // Handle login form
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model) {

        if ("admin".equals(username) && "1234".equals(password)) {
            model.addAttribute("message", "Login Successful!");
        } else {
            model.addAttribute("message", "Invalid Credentials!");
        }

        return "result"; // goes to result.html
    }
}