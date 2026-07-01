package com.vcube.JobTrackerApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.JobTrackerApplication.Repo.JobApplicationRepository;
import com.vcube.JobTrackerApplication.model.JobApplication;
import com.vcube.JobTrackerApplication.model.Users;

@Service
public class UserJobApplicationService {

    @Autowired
    private JobApplicationRepository applicationRepo;

    
    // Get all applications
    public List<JobApplication> getAllApplications() {

        return applicationRepo.findAll();
    }

    
    // Get logged user applications
    public List<JobApplication> getUserApplications(Users user) {

        return applicationRepo.findByUserId(user.getId());
    }

    
    // Save application
    public void saveApplication(JobApplication application) {

        applicationRepo.save(application);
    }
}