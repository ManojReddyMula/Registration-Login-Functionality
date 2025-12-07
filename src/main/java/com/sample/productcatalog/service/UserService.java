package com.sample.productcatalog.service;

import com.sample.productcatalog.user.User;

public interface UserService {

	String register(User user);

	String login(String username, String password);

}
