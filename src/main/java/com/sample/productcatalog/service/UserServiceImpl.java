package com.sample.productcatalog.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sample.productcatalog.repository.UserRepository;
import com.sample.productcatalog.user.User;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository userRepository;
	

	@Override
	public String register(User user) {

		User userregister=userRepository.findByUsername(user.getUsername());
		
			if (userregister!=null) {
				System.out.println(" Email already registered");
			}
		userRepository.save(user);
			
		return "sucessfully registered";
		
	}
		
	
	@Override
	public String login(String username, String password) {
		
		User loginuser=userRepository.findByUsername(username);
		
		 if (loginuser == null) {
	            return "User not found!";
	        }

	        if (!loginuser.getPassword().equals(password)) {
	            return "Invalid password!";
	        }

	        return "Login successful!";
	}
	
	

}