package com.example.exam.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.exam.model.User;
import com.example.exam.service.UserService;

@Controller
public class LoginController {

    private final UserService service;

    public LoginController(UserService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model) {

        User user = service.login(username, password);

        if (user == null) {
            model.addAttribute("error", "Invalid Login");
            return "login";
        }

        if (user.getRole().equals("ADMIN")) {
            return "redirect:/admin";
        } else {
            return "redirect:/user";
        }
    }
}
