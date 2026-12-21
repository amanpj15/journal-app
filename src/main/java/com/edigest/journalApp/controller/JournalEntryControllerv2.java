package com.edigest.journalApp.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
	
	@GetMapping("/{userName}")                 //maan lete hai userName aayega hamare paas
	public ResponseEntity<?> getAllJournalEntriesOfUser(@PathVariable String userName){
		try {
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
	
		@PostMapping("{userName}")              //It is like saying hey spring pls take this data from the request and turn it into a java obj that I can use in my code
		public ResponseEntity<?> createEntry(@RequestBody JournalEntry myEntry, @PathVariable String userName) {	
		try {
			journalEntryService.saveEntry(myEntry, userName);
			return new ResponseEntity<>(myEntry, HttpStatus.CREATED);
		}catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping("/id/{myId}")
	public ResponseEntity<JournalEntry> getJournalEntryById(@PathVariable String myId) {
		Optional<JournalEntry> journalEntry= journalEntryService.findById(myId);
		if(journalEntry.isPresent()) {
			return new ResponseEntity<>(journalEntry.get(),HttpStatus.OK);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping("/id/{userName}/{myId}")
	public ResponseEntity<?> deleteJournalEntryById(@PathVariable String myId, 
													@PathVariable String userName) {
		JournalEntry flag = journalEntryService.deleteEntryById(myId, userName);
		if(flag == null)
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@PutMapping("/id/{userName}/{id}")        //have to give whole body to tell kaise krna hai update
	public ResponseEntity<?> updateJournalEntryById(@PathVariable String id, 
													@RequestBody JournalEntry newEntry,
													@PathVariable String userName) {
		JournalEntry old = journalEntryService.findById(id).orElse(null);
		if(old != null) {
			old.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().equals("")?newEntry.getTitle():old.getTitle());
			old.setContent(newEntry.getContent() != null && !newEntry.getContent().equals("")?newEntry.getContent():old.getContent());
			journalEntryService.saveEntry(old);
			return new ResponseEntity<>(HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>(HttpStatus.OK);
		}
	}
}
