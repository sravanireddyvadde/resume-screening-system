package com.example.resumescreening.controller;

import com.example.resumescreening.model.Job;
import com.example.resumescreening.model.CandidateScore;
import com.example.resumescreening.service.JobService;
import com.example.resumescreening.service.MatchingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/job")
public class JobController {
    private final JobService jobService;
    private final MatchingService matchingService;
    public JobController(JobService jobService, MatchingService matchingService) {
        this.jobService = jobService; this.matchingService = matchingService;
    }

    @PostMapping("/add")
    public ResponseEntity<?> addJob(@RequestBody Job job) {
        Job saved = jobService.addJob(job);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/rank")
    public ResponseEntity<?> rank(@RequestParam String jobId) {
        Job job = jobService.findByJobId(jobId);
        if (job == null) return ResponseEntity.badRequest().body("job not found");
        List<CandidateScore> ranked = matchingService.rankCandidates(job);
        return ResponseEntity.ok(ranked);
    }
}
