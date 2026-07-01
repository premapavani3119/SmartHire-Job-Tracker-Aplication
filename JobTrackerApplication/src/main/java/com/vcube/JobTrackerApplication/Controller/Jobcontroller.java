package com.vcube.JobTrackerApplication.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.vcube.JobTrackerApplication.Repo.JobRepository;


@Controller
public class Jobcontroller {
	
	@Autowired
	private JobRepository jobRepo;
	
	@GetMapping("/user/jobs")
	public String browseJobs(Model model){

	    model.addAttribute(
	            "jobs",
	            jobRepo.findAll()
	    );

	    return "User/jobs";
	}

}
