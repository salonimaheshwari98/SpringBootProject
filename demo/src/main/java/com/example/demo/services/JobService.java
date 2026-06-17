package com.example.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Applicant;
import com.example.demo.Entity.Job;
import com.example.demo.repositories.ApplicantJPARepository;
import com.example.demo.repositories.JobRepository;

@Service
public class JobService {
   
     @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ApplicantJPARepository applicantRepository;

    public Job createJob(Job job) {
        return jobRepository.save(job);
        
    }

    public Applicant addJobToApplicant(Long jobId, Long applicantId){
        Optional<Applicant> applicant=applicantRepository.findById(applicantId);
        Optional<Job> job=jobRepository.findById(jobId);
        if(applicant.isPresent() && job.isPresent()){
            Applicant existingApplicant=applicant.get();
            Job existingJob=job.get();

            existingApplicant.getJobs().add(existingJob);
            return applicantRepository.save(existingApplicant);
        }
        else{
            throw new RuntimeException("Applicant or Job not found with provided IDs");
        }
        
    }

    public List<Job> getAllTheJobs() {
        List<Job> allJobs = jobRepository.findAll();
        if(allJobs.isEmpty()){
            throw new RuntimeException("No jobs found in the database");
        }
        return allJobs;
    }

    public Job getJobById(Long id){
        return jobRepository.findJobById(id);
    }

    public Optional<Job> getJobByTitle(String title){
        return jobRepository.findByTitle(title);
    }

}
