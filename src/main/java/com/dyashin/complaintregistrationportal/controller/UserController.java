package com.dyashin.complaintregistrationportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dyashin.complaintregistrationportal.dto.UsersDTO;
import com.dyashin.complaintregistrationportal.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("users")
@CrossOrigin(origins = "http://localhost:5173",
allowCredentials="true")
public class UserController {
	
	@Autowired
	UserService service;

	@PostMapping("/register")
	public ResponseEntity<String> registerUser(@Valid @RequestBody UsersDTO users) {

	    boolean isRegistered = service.registerUser(users);

	    if (isRegistered) {
	        return ResponseEntity.ok("Registration Successful");
	    } else {
	        return ResponseEntity.status(HttpStatus.CONFLICT)
	                .body("Email already exists");
	    }
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> loginUser( @RequestParam String email, @RequestParam String password) {

	    boolean isLoggedIn = service.loginUser(email, password);

	    if (isLoggedIn) {
	        return ResponseEntity.ok("Login Successful");
	    } else {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	                .body("Invalid email or password");
	    }
	}
}
