package com.example.resumescreening.controller;

import com.example.resumescreening.model.Resume;
import com.example.resumescreening.service.ResumeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/resume")
public class ResumeController {
    private final ResumeService resumeService;
    public ResumeController(ResumeService resumeService) { this.resumeService = resumeService; }

    @PostMapping("/upload")
    public ResponseEntity<?> upload(@RequestParam String candidateId, @RequestParam MultipartFile file) {
        Resume saved = resumeService.saveResume(candidateId, file);
        return ResponseEntity.ok(saved);
    }
}
