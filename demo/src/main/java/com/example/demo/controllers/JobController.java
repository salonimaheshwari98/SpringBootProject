package com.example.demo.controllers;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpStatusCodeException;

import com.example.demo.Entity.Applicant;
import com.example.demo.Entity.Job;
import com.example.demo.services.JobService;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    
    @Autowired
    private JobService jobService;
     
    @PostMapping("/add")
    public ResponseEntity<Job> createJob(@RequestBody Job job) {
        Job createJob = jobService.createJob(job);
        return ResponseEntity.ok(createJob);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Job>> getAllTheJobs(){
        List<Job> jobs=jobService.getAllTheJobs();
        return ResponseEntity.ok(jobs);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id){
        Job job=jobService.getJobById(id);
        return ResponseEntity.ok(job);
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<Job> getJobByTitle(@PathVariable String title){
      Optional<Job> job=jobService.getJobByTitle(title);
      if(job.isPresent()){
        return ResponseEntity.ok(job.get());
      }
      else{
         return ResponseEntity.notFound().build();
      }
    }

    @PostMapping("/add-applicant")
    public ResponseEntity<Applicant> addJobToApplicant(@RequestParam Long jobId, @RequestParam Long applicantId){
        Applicant updatedApplicant=jobService.addJobToApplicant(jobId, applicantId);
        return ResponseEntity.ok(updatedApplicant);
    }


}  
