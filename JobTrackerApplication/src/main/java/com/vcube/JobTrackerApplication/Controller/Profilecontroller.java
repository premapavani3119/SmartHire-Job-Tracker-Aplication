package com.vcube.JobTrackerApplication.Controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.vcube.JobTrackerApplication.Repo.JobRepository;
import com.vcube.JobTrackerApplication.Repo.UserRepository;
import com.vcube.JobTrackerApplication.model.Users;


@Controller
public class Profilecontroller {
	
	@Autowired
	private JobRepository jobRepo;
	
	 @Autowired
	    private UserRepository userRepo;

	
	@GetMapping("/user/profile")
	public String profile(
	Principal principal,
	Model model){

	 String username =
	         principal.getName();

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
