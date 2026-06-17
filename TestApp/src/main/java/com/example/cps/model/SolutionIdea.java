package com.example.cps.model;

public class SolutionIdea {

    private String name;
    private String description;
    private double score;

    public SolutionIdea() {}

    public SolutionIdea(String name,
                        String description,
                        double score) {

        this.name = name;
        this.description = description;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getScore() {
        return score;
    }
}