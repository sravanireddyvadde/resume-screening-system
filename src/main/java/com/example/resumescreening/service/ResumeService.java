package com.example.resumescreening.service;

import com.example.resumescreening.model.Resume;
import com.example.resumescreening.repository.ResumeRepository;
import com.example.resumescreening.util.TextExtractor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ResumeService {
    private final ResumeRepository repo;

    public ResumeService(ResumeRepository repo) { this.repo = repo; }

    public Resume saveResume(String candidateId, MultipartFile file) {
        String text = TextExtractor.extractText(file);
        Resume r = new Resume(candidateId, text);
        return repo.save(r);
    }
}
