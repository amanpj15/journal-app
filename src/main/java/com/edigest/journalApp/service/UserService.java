package com.edigest.journalApp.service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import com.edigest.journalApp.entity.JournalEntry;
import com.edigest.journalApp.entity.User;
import com.edigest.journalApp.repository.JournalEntryRepository;
import com.edigest.journalApp.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Component
public class UserService {

	@Autowired
	private UserRepository userRepository;
	
	private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
	
	private static final Logger logger = LoggerFactory.getLogger(UserService.class);
	
	public User saveNewUser(User user) {
		user.setPassword(passwordEncoder.encode(user.getUserName()));
		user.setRoles(Arrays.asList("USER"));
		logger.info("New User added successfully");
		return userRepository.save(user);
	}
	
	public User saveAdmin(User user) {
		user.setPassword(passwordEncoder.encode(user.getUserName()));
		user.setRoles(Arrays.asList("USER", "ADMIN"));
		System.out.println(user.getPassword());
		System.out.println(user.getRoles());
		logger.info("New Admin added successfully");
		return userRepository.save(user);
	}
	
	
	public User saveUser(User user) {
	    logger.info("saveUser method executing");
		return userRepository.save(user);
	}

	public Optional<User> getJournalEntryById(String myId) {
		 return userRepository.findById(myId);
	}

	public User deleteEntryById(String myId) {
		User user = userRepository.findById(myId).orElse(null);
		if(user != null)
			userRepository.deleteById(myId);
		return user;
	}

//	public JournalEntry updateEntryById(String id, JournalEntry myEntry) {
//		return journalEntryRepository.save(myEntry);
//	}

	public List<User> getAllEntries() {
		logger.info("Fetching all user entries");
		return (List<User>) userRepository.findAll();
	}

	public User findByUserName(String username) {
		logger.info("Fetching user by username");
		return userRepository.findByUserName(username);
	}

	public User findUserByName(String userName) {
		 logger.info("Executing findUserByName method");
		 return userRepository.findByUserName(userName);
	}
}
