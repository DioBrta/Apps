package com.example.cps.model;

public class ProblemRequest {

    private String problem;
    private String area;
    private String targetUsers;
    private String constraints;
    private int numIdeas;

    public String getProblem() {
        return problem;
    }

    public void setProblem(String problem) {
        this.problem = problem;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getTargetUsers() {
        return targetUsers;
    }

    public void setTargetUsers(String targetUsers) {
        this.targetUsers = targetUsers;
    }

    public String getConstraints() {
        return constraints;
    }

    public void setConstraints(String constraints) {
        this.constraints = constraints;
    }

    public int getNumIdeas() {
        return numIdeas;
    }

    public void setNumIdeas(int numIdeas) {
        this.numIdeas = numIdeas;
    }
}