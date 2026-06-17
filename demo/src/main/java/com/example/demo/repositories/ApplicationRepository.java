package com.example.demo.repositories;

import org.springframework.data.repository.CrudRepository;

import com.example.demo.Entity.Applicant;

public interface ApplicationRepository extends CrudRepository<Applicant, Long> {
    // Additional custom query methods can be defined here if needed
    
}
