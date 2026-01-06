package com.dyashin.complaintregistrationportal.serviceimpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dyashin.complaintregistrationportal.entity.Admin;
import com.dyashin.complaintregistrationportal.repository.AdminRepository;
import com.dyashin.complaintregistrationportal.service.AdminService;
@Service

public class AdminServiceImpl implements AdminService {
	@Autowired
	AdminRepository adminRepo;


	@Override
	public boolean loginAdmin(String userName, String password) {
		Optional<Admin> userNameAndPassword = adminRepo.findByUserNameAndPassword(userName, password);
		if (userNameAndPassword.isPresent()) {
			return true;
		} else {
			return false;
		}
	}

}
