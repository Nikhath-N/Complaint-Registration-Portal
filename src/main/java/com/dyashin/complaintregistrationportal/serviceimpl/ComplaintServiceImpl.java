package com.dyashin.complaintregistrationportal.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dyashin.complaintregistrationportal.dto.ComplaintsDTO;
import com.dyashin.complaintregistrationportal.entity.Complaints;
import com.dyashin.complaintregistrationportal.entity.Users;
import com.dyashin.complaintregistrationportal.exception.ComplaintNotFoundException;
import com.dyashin.complaintregistrationportal.repository.ComplaintsRepository;
import com.dyashin.complaintregistrationportal.repository.UserRepository;
import com.dyashin.complaintregistrationportal.service.ComplaintService;
@Service
public class ComplaintServiceImpl implements ComplaintService {

	@Autowired
	ComplaintsRepository complaintRepo;

	@Autowired
	UserRepository userRepo;

	@Override
	public boolean raiseComplaint(ComplaintsDTO complaint) {
//		Optional<Users> fetchedId = userRepo.findById(userId);
//		if (fetchedId.isEmpty()) {
//			return false;
//		}
		Complaints complaints = new Complaints();
//		complaints.setUsers(fetchedId.get());
		complaints.setTitle(complaint.getTitle());
		complaints.setDescription(complaint.getDescription());
		complaints.setStatus("Pending");
		Complaints isSaved = complaintRepo.save(complaints);
		if (isSaved != null) {
			return true;
		}
		return false;

	}
	@Override
	public List<Complaints> getComplaintsByUser(int userId) {
	    return complaintRepo.findByUsers_UserId(userId);
	}

	@Override
	public List<Complaints> getAllComplaints() {
		return complaintRepo.findAll();
	}

	@Override
	public Complaints getComplaintById(int complaintId) {
		Optional<Complaints> fetchedId = complaintRepo.findById(complaintId);
		if (fetchedId.isEmpty()) {
		throw  new ComplaintNotFoundException("Complaint not found with id: " + complaintId);	
		}
		return fetchedId.get();
	}

	@Override
	public Complaints updateComplaint(int complaintId, String status, String adminComment) {
		Optional<Complaints> fetchedId = complaintRepo.findById(complaintId);
		if (fetchedId.isEmpty()) {
			throw new ComplaintNotFoundException("Complaint not found with id: " + complaintId);
		}
		Complaints complaints = fetchedId.get();
		complaints.setStatus(status);
		complaints.setAdminComment(adminComment);
		
		Complaints isUpdated = complaintRepo.save(complaints);
		if(isUpdated!=null) {
			return isUpdated;
		}
		return null;

	}

}
