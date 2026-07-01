package com.vcube.JobTrackerApplication.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.vcube.JobTrackerApplication.Repo.UserRepository;
import com.vcube.JobTrackerApplication.model.Users;

@Service
public class CustomUserDetailsService  implements UserDetailsService{

	@Autowired
	private UserRepository userRepo;
	
	
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		Users user = userRepo.findByUsername(username)
	            .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

	        System.out.println(">>> Login attempt: " + user.getUsername());
	        System.out.println(">>> Role from DB:  " + user.getRole());

	        return User.withUsername(user.getUsername())
	                .password(user.getPassword())
	                .authorities(new SimpleGrantedAuthority(user.getRole()))// pass exactly as stored: "ROLE_ADMIN" / "ROLE_USER"
	                .build();
	    }
	}
	

