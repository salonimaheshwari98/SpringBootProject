package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Applicant;

public interface ApplicantJPARepository extends JpaRepository<Applicant, Long> {
    // Additional custom query methods can be defined here if needed

    List<Applicant> findByStatus(String status);
    
}
