package com.vcube.JobTrackerApplication.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.JobTrackerApplication.model.Status;
public interface StatusRepository extends JpaRepository<Status, Long> {

}
