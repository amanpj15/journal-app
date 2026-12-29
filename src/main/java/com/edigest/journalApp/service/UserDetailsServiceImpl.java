package com.edigest.journalApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User.UserBuilder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.edigest.journalApp.entity.User;
import com.edigest.journalApp.repository.UserRepository;
//UserDetailsService is a core interface in SS that loads user-specific data for auth.
//When we want to auth users against a DB instead of hardcoded values, 
//we need to create our own implementation of this interface.

@Component
public class UserDetailsServiceImpl implements UserDetailsService{

	@Autowired
	private UserRepository userRepository;

	@Override //automatically called by Spring Security when someone tries to authenticate.
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = userRepository.findByUserName(username);
		if(user != null) {
			UserDetails userDetails = org.springframework.security.core.userdetails.User.builder()
			.username(user.getUserName())
			.password(user.getPassword())
			.roles(user.getRoles().toArray(new String[0])).build();
			return userDetails;
		}
		throw new UsernameNotFoundException("User not found with username:" + username);
	}
	//User.builder() returns a builder object, whereas User.builder().build() returns an object implementing Spring Security's UserDetails interface.

}
