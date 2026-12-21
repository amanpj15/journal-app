package com.edigest.journalApp.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import com.edigest.journalApp.entity.JournalEntry;
import com.edigest.journalApp.entity.User;
import com.edigest.journalApp.repository.JournalEntryRepository;
import com.edigest.journalApp.repository.UserRepository;

@Component
public class UserService {

	@Autowired
	private UserRepository userRepository;
	
	public User saveEntry(User user) {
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
		return (List<User>) userRepository.findAll();
	}

	public User findByUserName(String username) {
		return userRepository.findByUserName(username);
	}
}
