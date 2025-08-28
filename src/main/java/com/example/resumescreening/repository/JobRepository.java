package com.example.resumescreening.repository;

import com.example.resumescreening.model.Job;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JobRepository extends MongoRepository<Job, String> {
    Job findByJobId(String jobId);
}
