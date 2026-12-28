package com.edigest.journalApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.edigest.journalApp.entity.User;
import com.edigest.journalApp.service.UserService;

@RestController
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/all-users")
	public ResponseEntity<List<User>> getAllUsers() {
		List<User> all = userService.getAllEntries();
		if(all != null && !all.isEmpty()) {
			return new ResponseEntity<>(all, HttpStatus.OK);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@PostMapping("/create-admin-user")
	public ResponseEntity<?> createAdminUser(@RequestBody User user) {
		try {
			System.out.println(user);
			userService.saveAdmin(user);
				return new ResponseEntity<>("Admin User added successfully", HttpStatus.OK);
		} catch (Exception e) {
			System.out.println(e +"\n" + user);
			return new ResponseEntity<>("Admin not created", HttpStatus.BAD_REQUEST);
		}
	}

}
