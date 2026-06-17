package com.example.demo.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Applicant;
import com.example.demo.Entity.Applications;
import com.example.demo.repositories.ApplicantJPARepository;
import com.example.demo.repositories.ApplicationPagingandSortingRepository;
import com.example.demo.repositories.ApplicationRepository;
import org.springframework.cache.Cache;


@Service
public class ApplicantService {
    
    @Autowired
    private ApplicationRepository applicantRepository;
     
    @Autowired
    private ApplicationPagingandSortingRepository applicationPagingandSortingRepository;
    
    @Autowired
    private ApplicantJPARepository applicantJPARepository;
    
    @Autowired
    private CacheManager cacheManager;

    @Cacheable(value = "applicantsCache", key = "#root.methodName")
public List<Applicant> getAllApplicants() {
    Iterable<Applicant> all = applicantRepository.findAll();
    List<Applicant> allApplicants = new ArrayList<>();

    all.forEach(allApplicants::add);

    return allApplicants;
}

public List<Applicant> getApplicantsByStatus(String status) {
    return applicantJPARepository.findByStatus(status);
}


public Applicant saveApplicant(Applicant applicant) {

    if (applicant.getResume() != null) {
        applicant.getResume().setApplicant(applicant);
    }


    if (applicant.getApplications() != null) {
        for (Applications application : applicant.getApplications()) {
            application.setApplicant(applicant);
        }
    }
    

    Applicant savedApplicant = applicantJPARepository.save(applicant);

    Cache cache=cacheManager.getCache("applicantsCache");
    if(cache==null){
        throw new RuntimeException("Cache not found: applicantsCache");
    }

    List<Applicant> cachedApplicants=cache.get("getAllApplicants",List.class);
    if(cachedApplicants!=null){
        cachedApplicants.add(savedApplicant);
        cache.put("getAllApplicants", cachedApplicants);
    }

    return savedApplicant;
}



public Iterable<Applicant> getApplicantByPage(int page, int size) {
    return applicationPagingandSortingRepository.findAll(PageRequest.of(page, size));
    }

}
