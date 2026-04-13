package com.vcube.JobTrackerApplication.Repo;

import java.util.List;

import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.JobTrackerApplication.model.JopApplication;

public interface JobRepository  extends JpaRepository<JopApplication,Long>{
	List<JopApplication> findByUser(User user);
		
	}


