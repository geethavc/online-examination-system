package com.example.exam.controller;

import com.example.exam.service.QuestionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user")
public class UserController {

    private final QuestionService questionService;

    // ✅ Constructor Injection
    public UserController(QuestionService questionService) {
        this.questionService = questionService;
    }

    // User Dashboard
    @GetMapping("/dashboard")
    public String dashboard() {
        return "user-dashboard";
    }

    // Exam Page (SHOW QUESTIONS)
    @GetMapping("/exam")
    public String exam(Model model) {
        model.addAttribute("questions", questionService.getAllQuestions());
        return "exam";
    }

    // Result Page (Simple)
    @PostMapping("/result")
    public String result() {
        return "result";
    }
}
