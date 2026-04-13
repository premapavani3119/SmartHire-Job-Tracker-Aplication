package com.vcube.JobTrackerApplication.Repo;

import java.util.Optional;

import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long>{
	Optional<User> findByUsername(String username);
	}


