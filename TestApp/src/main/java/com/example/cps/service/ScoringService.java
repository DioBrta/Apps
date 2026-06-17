package com.example.cps.service;

import org.springframework.stereotype.Service;

@Service
public class ScoringService {

    public double calculateScore(
            double impact,
            double feasibility,
            double novelty,
            double cost,
            double risk,
            double time) {

        return impact +
               feasibility +
               novelty -
               cost -
               risk -
               time;
    }
}