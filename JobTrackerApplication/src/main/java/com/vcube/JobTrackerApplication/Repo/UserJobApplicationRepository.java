package com.vcube.JobTrackerApplication.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.JobTrackerApplication.model.JobApplication;

import com.vcube.JobTrackerApplication.model.Users;

public interface UserJobApplicationRepository extends JpaRepository<JobApplication,Long>{

	List<JobApplication> findByUser(Users user);
	
	
}
