package com.edigest.journalApp.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.edigest.journalApp.entity.JournalEntry;
import com.edigest.journalApp.entity.User;
import com.edigest.journalApp.service.JournalEntryService;
import com.edigest.journalApp.service.UserService;

@RestController
@RequestMapping("/journal")
public class JournalEntryControllerv2 {
	
	@Autowired
	private JournalEntryService journalEntryService;
	
	@Autowired
	private UserService userService;
	
	@GetMapping                  
	public ResponseEntity<?> getAllJournalEntriesOfUser(){
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			String userName = authentication.getName(); 
		
			User user = userService.findByUserName(userName);
			List<JournalEntry> all = user.getJournalEntry();
	//		List<JournalEntry> all = journalEntryService.getAllEntries();
	
			if (all != null && !all.isEmpty()) 
			    return new ResponseEntity<>(all, HttpStatus.OK);
		}catch (Exception e) {
			return new ResponseEntity<>("No Journal Entry for this user. First add journal entry to this user"
					,HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>("No Journal Entry for this user. First add journal entry to this user"
									,HttpStatus.NOT_FOUND);
	}
	
		@PostMapping            //It is like saying hey spring pls take this data from the request and turn it into a java obj that I can use in my code
		public ResponseEntity<?> createEntry(@RequestBody JournalEntry myEntry) {	
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			String userName = authentication.getName();
			journalEntryService.saveEntry(myEntry, userName);
			return new ResponseEntity<>(myEntry, HttpStatus.CREATED);
		}catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping("/id/{myId}")
	public ResponseEntity<JournalEntry> getJournalEntryById(@PathVariable String myId) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String userName = authentication.getName();
		User user = userService.findUserByName(userName);
		List<JournalEntry> collect = user.getJournalEntry().stream()
									     .filter(x -> x.getId().equals(myId))
									     .collect(Collectors.toList());
		if(!collect.isEmpty()) {
			Optional<JournalEntry> journalEntry= journalEntryService.findById(myId);
			if(journalEntry.isPresent()) {
				return new ResponseEntity<>(journalEntry.get(),HttpStatus.OK);
			}
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping("/id/{myId}")
	public ResponseEntity<?> deleteJournalEntryById(@PathVariable String myId) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String userName = authentication.getName();
		
		boolean removed = journalEntryService.deleteEntryById(myId, userName);
		if(removed)
			return new ResponseEntity<>("Deleted",HttpStatus.NO_CONTENT);
		else
			return new ResponseEntity<>("Not deleted",HttpStatus.NOT_MODIFIED);
	}
	
	@PutMapping("/id/{id}")        //have to give whole body to tell kaise krna hai update
	public ResponseEntity<?> updateJournalEntryById(@PathVariable String id, @RequestBody JournalEntry newEntry) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String userName = authentication.getName();
		User user = userService.findUserByName(userName);
		List<JournalEntry> collect = user.getJournalEntry().stream()
									     .filter(x -> x.getId().equals(id))
									     .collect(Collectors.toList());
		if(!collect.isEmpty()) {
			Optional<JournalEntry> journalEntry= journalEntryService.findById(id);
			if(journalEntry.isPresent()) {
				JournalEntry old = journalEntry.get();
				old.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().equals("")?newEntry.getTitle():old.getTitle());
				old.setContent(newEntry.getContent() != null && !newEntry.getContent().equals("")?newEntry.getContent():old.getContent());
				journalEntryService.saveEntry(old);
				return new ResponseEntity<>(HttpStatus.OK);
			}
		}
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
}
