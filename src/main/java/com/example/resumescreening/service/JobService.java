package com.example.resumescreening.service;

import com.example.resumescreening.model.Job;
import com.example.resumescreening.repository.JobRepository;
import org.springframework.stereotype.Service;

@Service
public class JobService {
    private final JobRepository repo;
    public JobService(JobRepository repo) { this.repo = repo; }
    public Job addJob(Job job) { return repo.save(job); }
    public Job findByJobId(String jobId) { return repo.findByJobId(jobId); }
}
