package com.example.cps.service;

import com.example.cps.model.SolutionIdea;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AiService {

    public String reframeProblem(String problem) {
        return "How can we improve: " + problem;
    }

    public String reverseQuestion(String problem) {
        return "How can we make this problem worse?";
    }

    public List<SolutionIdea> generateIdeas() {

        List<SolutionIdea> ideas = new ArrayList<>();

        ideas.add(new SolutionIdea(
                "AI Tutor",
                "Personal learning assistant",
                18));

        ideas.add(new SolutionIdea(
                "Gamification",
                "Reward based learning",
                15));

        ideas.add(new SolutionIdea(
                "Peer Mentoring",
                "Student support groups",
                12));

        return ideas;
    }
}