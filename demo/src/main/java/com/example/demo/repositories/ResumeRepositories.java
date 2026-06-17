package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Resume;

public interface ResumeRepositories extends JpaRepository<Resume, Long> {
    // Additional custom query methods can be defined here if needed
    
}
