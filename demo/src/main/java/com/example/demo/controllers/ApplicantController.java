package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Applicant;
import com.example.demo.services.ApplicantService;


@RestController
@RequestMapping("/api/applicants")
public class ApplicantController {
    
   
@Autowired   
 private ApplicantService applicantService;

 @GetMapping("/all")
 public List<Applicant> getAllApplicants() {
    System.out.println("Reached Controller");
    return applicantService.getAllApplicants();
}

@GetMapping("/status")
public List<Applicant> getApplicantsByStatus(@RequestParam String status) {
    return applicantService.getApplicantsByStatus(status);
}

@PostMapping("/add")
public Applicant saveApplicant(@RequestBody Applicant applicant) {
    return applicantService.saveApplicant(applicant);

}

@GetMapping("/pages")
public Iterable<Applicant> getApplicantByPage(@RequestParam int page, @RequestParam int size) {
    return applicantService.getApplicantByPage(page, size);
}
}
