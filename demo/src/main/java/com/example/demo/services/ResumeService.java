package com.example.demo.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Applicant;
import com.example.demo.Entity.Resume;
import com.example.demo.repositories.ApplicantJPARepository;
import com.example.demo.repositories.ResumeRepositories;

@Service
public class ResumeService {

    @Autowired
    ApplicantJPARepository applicantJPARepository;

    @Autowired
    ResumeRepositories resumeRepositories;

    public Resume addResume(Long applicantId, Resume resume) {
        Optional<Applicant> applicantOpt = applicantJPARepository.findById(applicantId);
        if(applicantOpt.isPresent()){
            Applicant applicant=applicantOpt.get();
            resume.setApplicant(applicant);
            Resume savedResume = resumeRepositories.save(resume);
            return savedResume;
        }
        else{
            throw new RuntimeException("Applicant not found with id: " + applicantId);
        }
    }
    
}
