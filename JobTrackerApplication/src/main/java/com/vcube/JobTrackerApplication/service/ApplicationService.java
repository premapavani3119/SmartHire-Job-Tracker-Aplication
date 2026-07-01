package com.vcube.JobTrackerApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.JobTrackerApplication.Repo.JobApplicationRepository;
import com.vcube.JobTrackerApplication.Repo.StatusRepository;
import com.vcube.JobTrackerApplication.model.JobApplication;
import com.vcube.JobTrackerApplication.model.Status;
import com.vcube.JobTrackerApplication.model.Users;

import jakarta.transaction.Transactional;

@Service
public class ApplicationService {

    @Autowired
    private JobApplicationRepository applicationRepo;

    @Autowired
    private StatusRepository statusRepository;

    
    // Total applications
    public long countAllApplications() {
        return applicationRepo.count();
    }

    
    // Get all applications
    public List<JobApplication> getAllApplications() {
        return applicationRepo.findAll();
    }

    
    // Get applications by user
    public List<JobApplication> getApplicationsByUser(Users user) {

        return applicationRepo
                .findByUserId(
                        user.getId()
                );
    }

    
    // Get application by ID
    public JobApplication getById(Long id) {

        return applicationRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Application not found"));
    }

    
    // Update application status
    public void updateStatus(Long applicationId,
                             Long statusId) {

        JobApplication application = getById(applicationId);

        Status status = statusRepository.findById(statusId)
                .orElseThrow(() ->
                        new RuntimeException("Status not found"));

        application.setStatus(status);

        applicationRepo.save(application);
    }

    
    // Delete single application
    public void deleteApplication(Long id) {

        applicationRepo.deleteById(id);
    }

    
    // Delete all applications by user
    @Transactional
    public void deleteApplicationsByUser(Users user) {

        applicationRepo.deleteByUser(user);
    }

    
    // Get all statuses
    public List<Status> getAllStatuses() {

        return statusRepository.findAll();
    }

    
//    public JobApplication saveApplication(JobApplication application) {
//
//        return applicationRepo.save(application);
//    }
    
    public JobApplication saveApplication(JobApplication application) {

        return applicationRepo.save(application);
    }
}