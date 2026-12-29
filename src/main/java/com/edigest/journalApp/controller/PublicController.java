package com.edigest.journalApp.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edigest.journalApp.entity.User;
import com.edigest.journalApp.service.UserService;
import com.edigest.journalApp.utils.JwtUtil;

@RestController
@RequestMapping("/public")
public class PublicController {
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private UserDetailsService userDetailsService;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	private static final Logger logger = LoggerFactory.getLogger(PublicController.class);
			
	@GetMapping("/health-check")
	String healthCheck() {
		return "Ok";
	}
	@PostMapping("/signup")
	public void signup(@RequestBody User user) {
		userService.saveNewUser(user);
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody User user) {
		try {
			authenticationManager.authenticate(new 
					UsernamePasswordAuthenticationToken(user.getUserName(), user.getPassword()));
			 UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUserName());
	            String jwt = jwtUtil.generateToken(userDetails.getUsername());
	            return new ResponseEntity<>("User Logged in successfully:\n" + jwt, HttpStatus.OK);
		} catch (Exception e) {
			logger.error("Exception occurred while createAuthenticationToken ", e);
	            return new ResponseEntity<>("Incorrect username or password", HttpStatus.BAD_REQUEST);
		}
	}
}
