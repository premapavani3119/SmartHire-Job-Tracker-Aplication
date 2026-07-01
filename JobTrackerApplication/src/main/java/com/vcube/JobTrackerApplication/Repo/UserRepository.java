package com.vcube.JobTrackerApplication.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.JobTrackerApplication.model.Users;

public interface UserRepository extends JpaRepository<Users, Long> {

   Optional <Users> findByUsername(String username);

}