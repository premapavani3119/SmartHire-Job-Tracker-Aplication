package com.vcube.JobTrackerApplication.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.JobTrackerApplication.model.Application;
import com.vcube.JobTrackerApplication.model.Users;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByUser(Users user);

}