package com.edigest.journalApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.edigest.journalApp.entity.User;
import com.edigest.journalApp.repository.UserRepository;
import com.edigest.journalApp.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired
	private UserService userService;
	@Autowired
	private UserRepository userRepository;
	
//	@GetMapping    //	Not reqd in SS will make this in the ADMIN
//	public List<User> getAll(){ return userService.getAllEntries();	}
	

//	Now we are not reciving UserName from the postman, instead we are getting UserName and Pass from SecurityContextHolder
	@PutMapping
	public ResponseEntity<?> updateUser(@RequestBody User user) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String userName = authentication.getName();//password not reqd to fetch, cuz if someone is here then he is authentic user
		
		User userInDb = userService.findByUserName(userName);
		userInDb.setUserName(user.getUserName());
		userInDb.setPassword(user.getPassword());
		userService.saveNewUser(userInDb);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		//Post this hamne jouornalEntry me changes kiya  hai user waale
	}
	
	@DeleteMapping 
	public ResponseEntity<?> deleteByUserId(){
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		System.out.println("Authenticated username: " + authentication.getName());
		userRepository.deleteByUserName(authentication.getName());
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
}