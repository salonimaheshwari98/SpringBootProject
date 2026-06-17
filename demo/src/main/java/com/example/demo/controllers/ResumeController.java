package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Resume;
import com.example.demo.services.ResumeService;

@RestController
@RequestMapping("/api")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @PostMapping("/{applicantId}/resume")
    ResponseEntity<Resume> addResume(@PathVariable Long applicantId, @RequestBody Resume resume) {
        Resume savedResume = resumeService.addResume(applicantId, resume);
        return ResponseEntity.ok(savedResume);

    }
    
}
