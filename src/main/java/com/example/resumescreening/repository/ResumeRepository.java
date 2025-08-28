package com.example.resumescreening.repository;

import com.example.resumescreening.model.Resume;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ResumeRepository extends MongoRepository<Resume, String> {
    Resume findByCandidateId(String candidateId);
}
