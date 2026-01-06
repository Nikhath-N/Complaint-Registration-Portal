package com.dyashin.complaintregistrationportal.service;

import com.dyashin.complaintregistrationportal.dto.UsersDTO;
import com.dyashin.complaintregistrationportal.entity.Users;

public interface UserService {
	

	boolean registerUser(UsersDTO user);

	boolean loginUser(String email, String password);
}
