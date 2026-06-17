package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Applications;
import com.example.demo.services.APPLICATIONSService;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
    
    @Autowired
    private APPLICATIONSService applicationsService;

    @PostMapping("/{applicantId}")
    public ResponseEntity<Applications> createApplications(@PathVariable Long applicantId, @RequestBody Applications application) {
        Applications savedApplication = applicationsService.saveApplication(applicantId,application);
        return ResponseEntity.ok(savedApplication);

    }
}
