package com.dyashin.complaintregistrationportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dyashin.complaintregistrationportal.dto.ComplaintsDTO;
import com.dyashin.complaintregistrationportal.entity.Complaints;
import com.dyashin.complaintregistrationportal.service.ComplaintService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("complaint")
@CrossOrigin(origins = "http://localhost:5173")
public class ComplaintController {
	@Autowired
	ComplaintService service;

	@PostMapping("/add")
	public ResponseEntity<String> addComplaint(@Valid  @RequestBody ComplaintsDTO complaint) {

//	    Integer userId = (Integer) session.getAttribute("userId");

//	    if (userId == null) {
//	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//	                .body("User not logged in");
//	    }

	    service.raiseComplaint(complaint);
	    return ResponseEntity.ok("Complaint added successfully");
	}


	@PutMapping("/update")
	public ResponseEntity<?> updateComplaint(@Valid @RequestParam int complaintId, @RequestParam String status,
			@RequestParam String adminComment) {
		Complaints updateComplaint = service.updateComplaint(complaintId, status, adminComment);
		if (updateComplaint != null) {

			return ResponseEntity.status(HttpStatus.OK).body("Updated Sucessfully");
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to Update");
		}

	}

	@GetMapping("/getUser")
	public ResponseEntity<?> userComplaint(@RequestParam int userId) {
		List<Complaints> complaintsByUser = service.getComplaintsByUser(userId);
		if (complaintsByUser.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No records found");
		} else {
			return ResponseEntity.status(HttpStatus.OK).body(complaintsByUser);
		}

	}

	@GetMapping("/getAll")
	public ResponseEntity<?> getAllComplaints() {
		List<Complaints> allComplaints = service.getAllComplaints();
		if (allComplaints.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No records found");
		} else {
			return ResponseEntity.status(HttpStatus.OK).body(allComplaints);
		}

	}

	@GetMapping("/getById/{complaintId}")
	public ResponseEntity<?> getById(@PathVariable int complaintId) {
		Complaints complaintById = service.getComplaintById(complaintId);
		if (complaintById != null) {
			return ResponseEntity.status(HttpStatus.OK).body(complaintById);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("ID not found");
		}

	}

}
