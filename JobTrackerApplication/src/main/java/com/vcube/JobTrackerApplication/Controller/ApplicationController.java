package com.vcube.JobTrackerApplication.Controller;

import java.security.Principal;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.vcube.JobTrackerApplication.Repo.JobApplicationRepository;
import com.vcube.JobTrackerApplication.Repo.JobRepository;
import com.vcube.JobTrackerApplication.Repo.StatusRepository;
import com.vcube.JobTrackerApplication.Repo.UserRepository;
import com.vcube.JobTrackerApplication.model.Job;
import com.vcube.JobTrackerApplication.model.JobApplication;
import com.vcube.JobTrackerApplication.model.Status;
import com.vcube.JobTrackerApplication.model.Users;
import com.vcube.JobTrackerApplication.service.ApplicationService;

@Controller
@RequestMapping("/user")
public class ApplicationController {
	
	 @Autowired
	    private JobApplicationRepository applicationRepo;


    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private JobRepository jobRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private StatusRepository statusRepo;

    @PostMapping("/apply/{id}")
    public String applyJob(@PathVariable Long id,
                           Principal principal) {

        Users user = userRepo
                .findByUsername(principal.getName())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Job job = jobRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Job not found"));

        Status appliedStatus =
                statusRepo.findById(1L)
                        .orElseThrow(() ->
                                new RuntimeException("Status not found"));

        JobApplication application =
                new JobApplication();

        application.setUser(user);
        application.setJob(job);
        application.setStatus(appliedStatus);
        application.setAppliedDate(LocalDate.now());

        applicationService.saveApplication(application);

        return "redirect:/user/jobs?success";
    }
    @GetMapping("/user/applications")
    public String viewApplications(
            Principal principal,
            Model model){

        String username = principal.getName();

        Users user = userRepo
                .findByUsername(username)
                .orElseThrow();

        model.addAttribute(
                "applications",
                applicationRepo.findByUserId(
                        user.getId()
                )
        );

        return "applications";
    }
    
    //profile method
    @GetMapping("/profile")
    public String profile(
            Principal principal,
            Model model){

        String username = principal.getName();

        Users user = userRepo
                .findByUsername(username)
                .orElseThrow();

        model.addAttribute(
                "user",
                user
        );

        return "profile";
    }
}

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
