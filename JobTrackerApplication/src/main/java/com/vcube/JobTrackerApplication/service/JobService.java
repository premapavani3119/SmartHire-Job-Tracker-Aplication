package com.vcube.JobTrackerApplication.service;

import java.util.List;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.JobTrackerApplication.Repo.JobRepository;
import com.vcube.JobTrackerApplication.model.JopApplication;

@Service
public class JobService {

	@Autowired
	private JobRepository jobrepo;

	public List<JopApplication> getJobs(User user) {
		return jobrepo.findByUser(user);
	}

	public void save(JopApplication job) {
		jobrepo.save(job);
	}
}
