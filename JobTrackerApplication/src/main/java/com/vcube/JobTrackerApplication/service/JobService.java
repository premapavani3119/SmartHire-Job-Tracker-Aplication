package com.vcube.JobTrackerApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.JobTrackerApplication.Repo.JobRepository;
import com.vcube.JobTrackerApplication.model.Job;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepo;

    // Get all jobs
    public List<Job> getAllJobs() {
        return jobRepo.findAll();
    }

    // Save new job or update existing job
    public void save(Job job) {
        jobRepo.save(job);
    }

    // Get job by id
    public Job getById(Long id) {
        return jobRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Job not found with id : " + id));
    }

    // Delete job
    public void deleteJob(Long id) {
        jobRepo.deleteById(id);
    }

    // Count jobs
    public long countAllJobs() {
        return jobRepo.count();
    }
}