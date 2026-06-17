package com.example.demo.repositories;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.example.demo.Entity.Applicant;

public interface ApplicationPagingandSortingRepository extends PagingAndSortingRepository<Applicant, Long> {
    // Additional methods for pagination can be defined here if needed
    
}
