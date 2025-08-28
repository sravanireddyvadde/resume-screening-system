package com.example.resumescreening.model;

public class CandidateScore {
    private String candidateId;
    private double score;

    public CandidateScore() {}
    public CandidateScore(String candidateId, double score) { this.candidateId = candidateId; this.score = score; }

    public String getCandidateId() { return candidateId; }
    public double getScore() { return score; }
}
