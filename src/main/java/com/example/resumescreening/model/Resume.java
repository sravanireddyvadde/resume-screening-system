package com.example.resumescreening.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "resumes")
public class Resume {
    @Id
    private String id;
    private String candidateId;
    private String text;

    public Resume() {}

    public Resume(String candidateId, String text) {
        this.candidateId = candidateId;
        this.text = text;
    }

    public String getId() { return id; }
    public String getCandidateId() { return candidateId; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public void setCandidateId(String candidateId) { this.candidateId = candidateId; }
}
