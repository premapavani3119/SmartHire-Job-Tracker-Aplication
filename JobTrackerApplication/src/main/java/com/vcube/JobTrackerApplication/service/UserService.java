package com.vcube.JobTrackerApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.JobTrackerApplication.Repo.UserRepository;
import com.vcube.JobTrackerApplication.model.Users;


@Service  // ← Marks this as a Spring-managed bean
public class UserService {
	

	@Autowired
	private ApplicationService applicationService;
	
	
	
@Autowired
    private final UserRepository userRepository;  // ← instance, not static

    // Spring injects the repository instance here
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ← Remove static — static methods can't use injected instances
    public long countAllUsers() {
        return userRepository.count();  // ← called on the injected instance
    }
    
    public List<Users> getAllUsers(){
        return userRepository.findAll();
        }
    
    public void deleteUser(Long id) {

        Users user = getUserById(id);

        
        // Delete all applications first
        applicationService.deleteApplicationsByUser(user);

        
        // Then delete user
        userRepository.deleteById(id);
    }

	public Users getUserById(Long id) {
		
		 Optional<Users> user = userRepository.findById(id);

	        return user.orElse(null);
	    }

	public void saveUser(Users user) {
		userRepository.save(user);
	}

	
}
	
	
	
	
	
	
	
	
	
	
	
	

	




