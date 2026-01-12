package com.example.exam.controller;

import com.example.exam.model.Question;
import com.example.exam.service.QuestionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final QuestionService questionService;

    // ✅ Constructor Injection (MOST IMPORTANT)
    public AdminController(QuestionService questionService) {
        this.questionService = questionService;
    }

    // Admin Dashboard
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("questions", questionService.getAllQuestions());
        return "admin-dashboard";
    }

    // Add Question Page
    @GetMapping("/add-question")
    public String addQuestionForm(Model model) {
        model.addAttribute("question", new Question());
        return "add-question";
    }

    // Save Question
    @PostMapping("/save-question")
    public String saveQuestion(@ModelAttribute Question question) {
        questionService.saveQuestion(question);
        return "redirect:/admin/dashboard";
    }

    // Delete Question
    @GetMapping("/delete/{id}")
    public String deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return "redirect:/admin/dashboard";
    }
}
