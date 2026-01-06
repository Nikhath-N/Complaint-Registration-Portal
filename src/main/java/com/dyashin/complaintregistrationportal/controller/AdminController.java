package com.dyashin.complaintregistrationportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dyashin.complaintregistrationportal.dto.AdminDTO;
import com.dyashin.complaintregistrationportal.service.AdminService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("admin" )
@CrossOrigin(origins = "http://localhost:5173")
public class AdminController {

	@Autowired
	AdminService service;

	@PostMapping("/login")
	public ResponseEntity<?> loginAdmin(@RequestParam String email, @RequestParam String password) {
		boolean loginAdmin = service.loginAdmin(email, password);
		if (loginAdmin) {
			return ResponseEntity.status(HttpStatus.OK).body("Login sucessfull");
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Login Unsucessfull");
		}
	}
}
