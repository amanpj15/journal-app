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
@RequestMapping("/user")
public class UserController {
	@Autowired
	private UserService userService;
	
	@GetMapping
	public List<User> getAll(){
		return userService.getAllEntries();
	}
	
	@PostMapping
	public void createUser(@RequestBody User user) {
		userService.saveEntry(user);
	}
	
	@PutMapping("/{userName}")                  //in req body we'll recieve user name and pass so we can update in here
	public ResponseEntity<?> updateUser(@RequestBody User user, @PathVariable String userName) {
		User userInDb = userService.findByUserName(userName);
		if(userInDb != null) {
			userInDb.setUserName(user.getUserName());
			userInDb.setPassword(user.getPassword());
			userService.saveEntry(userInDb);
		}
		return new ResponseEntity<>(HttpStatus.OK);
		//Post this hamne jouornalEntry me changes kiya  hai user waale
	}
}