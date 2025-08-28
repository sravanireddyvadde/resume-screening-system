package com.example.resumescreening.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "jobs")
public class Job {
    @Id
    private String id;
    private String jobId;
    private String title;
    private String description;

    public Job() {}

    public Job(String jobId, String title, String description) {
        this.jobId = jobId; this.title = title; this.description = description;
    }

    public String getId() { return id; }
    public String getJobId() { return jobId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
}
