package com.edigest.journalApp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.edigest.journalApp.entity.JournalEntry;

@RestController
@RequestMapping("/_journal")
public class JournalEntryController {
	
	private Map<Long, JournalEntry> journalEntries = new HashMap<>();
	
	@GetMapping        //localhost:8080/journal   by default this will call on Get
	public List<JournalEntry> getAll(){
		return new ArrayList<>(journalEntries.values());
	}
	
				
//	@PostMapping //since this is post so we have to create a resource, we'll give it in body of postman
//	public void createEntry() {
	@PostMapping("{userName}")              //It is like saying hey spring pls take this data from the request and turn it into a java obj that I can use in my code
	public boolean createEntry(@RequestBody JournalEntry myEntry, @PathVariable String userName) {	
//		journalEntries.put(myEntry.getId(), myEntry);
		return true;
	}
	
	
	@GetMapping("/id/{myId}")
	public JournalEntry getJournalEntryById(@PathVariable Long myId) {
		return journalEntries.get(myId);
	}
	
	@DeleteMapping("/id/{myId}")
	public JournalEntry deleteJournalEntryById(@PathVariable Long myId) {
		return journalEntries.remove(myId);
	}
	
	@PutMapping("/id/{id}")                   //have to give whole body to tell kaise krna hai update
	public JournalEntry updateJournalEntryById(@PathVariable Long id, @RequestBody JournalEntry myEntry) {
		return journalEntries.put(id, myEntry);
	}
}
