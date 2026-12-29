package com.edigest.journalApp.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import com.edigest.journalApp.entity.JournalEntry;
import com.edigest.journalApp.entity.User;
import com.edigest.journalApp.repository.JournalEntryRepository;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class JournalEntryService {

	@Autowired
	private JournalEntryRepository journalEntryRepository;
	
	@Autowired
	private UserService userService; 
	
	@Transactional
	public void saveEntry(JournalEntry journalEntry, String userName) {
		User user = userService.findByUserName(userName);
		journalEntry.setDate(LocalDateTime.now());
		JournalEntry saved = journalEntryRepository.save(journalEntry);
		user.getJournalEntry().add(saved); //user ki JournalEntry list me jo hame mili hai wo patak dunga
//		log.info("saveEntry executed");
		userService.saveUser(user);
	}
	
	public void saveEntry(JournalEntry journalEntry) {
		journalEntryRepository.save(journalEntry);
	}

	public Optional<JournalEntry> getJournalEntryById(String myId) {
		 return journalEntryRepository.findById(myId);
	}

	@Transactional
	public boolean deleteEntryById(String myId, String userName) {
		boolean removed = false;
		try {
			User user = userService.findByUserName(userName);
			removed = user.getJournalEntry().removeIf(e -> e.getId().equals(myId)); //if journalEntries ki koi ID hamare ID hogi toh we are removing it
			if(removed) {
				userService.saveUser(user);
				journalEntryRepository.deleteById(myId);
			}
		}catch (Exception e) {
			System.out.println(e);
			throw new RuntimeException("An error occur while deleting");
		}
		return removed;
	}
//	public JournalEntry updateEntryById(String id, JournalEntry myEntry) {
//		return journalEntryRepository.save(myEntry);
//	}

	public List<JournalEntry> getAllEntries() {
		return (List<JournalEntry>) journalEntryRepository.findAll();
	}

	public Optional<JournalEntry> findById(String id) {
		return journalEntryRepository.findById(id);
	}
}
