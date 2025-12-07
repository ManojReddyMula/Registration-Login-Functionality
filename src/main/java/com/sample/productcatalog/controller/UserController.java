package com.sample.productcatalog.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sample.productcatalog.service.UserService;
import com.sample.productcatalog.user.User;


@RestController
@RequestMapping("/app/v1")
public class UserController {
	
	
	@Autowired
	UserService userService;
	
	@PostMapping("/registeruser")
	public String  register(@RequestBody User user) {
    return userService.register(user);
    
		
	}
	@PostMapping("/loginuser/{username}/{password}")
	public String login(@PathVariable String username,
	                    @PathVariable String password) {
		
	    return userService.login(username, password);
	}



}
