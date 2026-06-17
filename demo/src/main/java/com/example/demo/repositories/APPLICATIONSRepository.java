package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Applications;

public interface APPLICATIONSRepository extends JpaRepository<Applications, Long> {
    
}
