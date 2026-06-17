package com.example.demo.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Applications;
import com.example.demo.repositories.APPLICATIONSRepository;
import com.example.demo.repositories.ApplicantJPARepository;
import com.example.demo.Entity.Applicant;

@Service
public class APPLICATIONSService {
    
    @Autowired
    private APPLICATIONSRepository applicationsRepository;
    
    @Autowired
    private ApplicantJPARepository applicantJPARepository;

     public Applications saveApplication(Long applicantId, Applications application) {
        // Set the applicant ID for the application
        
        Optional<Applicant> optionalApplicant = applicantJPARepository.findById(applicantId);
        if(optionalApplicant.isPresent()){
            Applicant applicant = optionalApplicant.get();
            application.setApplicant(applicant);
            return applicationsRepository.save(application); 
        }   
        else{
            throw new RuntimeException("Applicant not found with id: " + applicantId);
        }
      }

     // Add methods to handle business logic related to Applications here
}
