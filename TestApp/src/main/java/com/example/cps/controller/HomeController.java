package com.example.cps.controller;

import com.example.cps.service.AiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @Autowired
    private AiService aiService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/analyze")
    public String analyze(
            @RequestParam String problem,
            Model model) {

        model.addAttribute(
                "reframedProblem",
                aiService.reframeProblem(problem));

        model.addAttribute(
                "reverseQuestion",
                aiService.reverseQuestion(problem));

        model.addAttribute(
                "ideas",
                aiService.generateIdeas());

        return "index";
    }
}