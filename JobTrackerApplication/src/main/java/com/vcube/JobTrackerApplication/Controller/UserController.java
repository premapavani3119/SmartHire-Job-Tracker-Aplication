package com.vcube.JobTrackerApplication.Controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.vcube.JobTrackerApplication.Repo.JobRepository;

@Controller
@RequestMapping("/user")
public class UserController {
	@Autowired
	JobRepository jobRepo;
	

    @GetMapping("/dashboard")
    public String userDashboard(Model model, Principal principal) {
        model.addAttribute("username", principal.getName()); // logged in username
        model.addAttribute("jobs",
                jobRepo.findAll());
        return "User/userdashboard";
    }
    
    
//    @GetMapping("/jobs")
//    public String viewJobs(Model model) {
//
//        model.addAttribute("jobs", jobRepo.findAll());
//
//        return "User/jobs";
//    }
    
    
   
 }