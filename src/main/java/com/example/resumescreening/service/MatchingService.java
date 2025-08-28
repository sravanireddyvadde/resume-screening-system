package com.example.resumescreening.service;

import com.example.resumescreening.model.CandidateScore;
import com.example.resumescreening.model.Job;
import com.example.resumescreening.model.Resume;
import com.example.resumescreening.repository.ResumeRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class MatchingService {
    private final ResumeRepository resumeRepo;
    public MatchingService(ResumeRepository resumeRepo) { this.resumeRepo = resumeRepo; }

    // Very simple TF (term frequency) + cosine similarity implementation for demo purposes
    public List<CandidateScore> rankCandidates(Job job) {
        List<Resume> resumes = resumeRepo.findAll();
        String jobText = (job.getTitle() + " " + job.getDescription()).toLowerCase();

        Map<String, Integer> jobFreq = termFreq(jobText);

        List<CandidateScore> scores = new ArrayList<>();
        for (Resume r : resumes) {
            String txt = Optional.ofNullable(r.getText()).orElse("").toLowerCase();
            Map<String, Integer> resFreq = termFreq(txt);
            double sim = cosineSimilarity(jobFreq, resFreq);
            scores.add(new CandidateScore(r.getCandidateId(), sim));
        }

        return scores.stream().sorted(Comparator.comparingDouble(CandidateScore::getScore).reversed()).collect(Collectors.toList());
    }

    private Map<String,Integer> termFreq(String text) {
        Map<String,Integer> map = new HashMap<>();
        String[] tokens = text.replaceAll("[^a-z0-9 ]+", " ").split("\\s+");
        for (String t : tokens) {
            if (t.length() < 2) continue;
            map.put(t, map.getOrDefault(t,0)+1);
        }
        return map;
    }

    private double cosineSimilarity(Map<String,Integer> a, Map<String,Integer> b) {
        Set<String> terms = new HashSet<>();
        terms.addAll(a.keySet()); terms.addAll(b.keySet());
        double dot=0, na=0, nb=0;
        for (String t : terms) {
            int va = a.getOrDefault(t,0);
            int vb = b.getOrDefault(t,0);
            dot += va*vb;
            na += va*va;
            nb += vb*vb;
        }
        if (na==0 || nb==0) return 0.0;
        return dot / (Math.sqrt(na)*Math.sqrt(nb));
    }
}
