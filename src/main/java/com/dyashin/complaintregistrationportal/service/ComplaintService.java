package com.dyashin.complaintregistrationportal.service;

import java.util.List;

import com.dyashin.complaintregistrationportal.dto.ComplaintsDTO;
import com.dyashin.complaintregistrationportal.entity.Complaints;

public interface ComplaintService {
	
	 boolean raiseComplaint(ComplaintsDTO complaint);

	    List<Complaints> getComplaintsByUser(int userId);

	    List<Complaints> getAllComplaints();

	    Complaints getComplaintById(int complaintId);

	    Complaints updateComplaint(int complaintId, String status, String adminComment);

}
