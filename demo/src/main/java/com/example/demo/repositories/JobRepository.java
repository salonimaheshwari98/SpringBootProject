package com.example.demo.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Job;

public interface JobRepository extends JpaRepository<Job, Long> {
    public Job findJobById(Long id);
    public Optional<Job> findByTitle(String title);
}
