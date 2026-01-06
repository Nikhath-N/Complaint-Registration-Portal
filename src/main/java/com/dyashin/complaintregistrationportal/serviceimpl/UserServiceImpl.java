package com.dyashin.complaintregistrationportal.serviceimpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dyashin.complaintregistrationportal.dto.UsersDTO;
import com.dyashin.complaintregistrationportal.entity.Users;
import com.dyashin.complaintregistrationportal.repository.UserRepository;
import com.dyashin.complaintregistrationportal.service.UserService;
@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public boolean registerUser(UsersDTO user) {
		  Optional<Users> byEmail = userRepository.findByEmail(user.getEmail());
		  if(byEmail.isPresent()) {
			  return false;
		  }
		  
		Users users=new Users();
		users.setName(user.getName());
		users.setEmail(user.getEmail());
		users.setPassword(user.getPassword());
		users.setPhone(user.getPhone());
		
		Users isSaved = userRepository.save(users);
		if(isSaved!=null) {
			return true;
		}else {
			return false;
		}
	}

	@Override
	public boolean loginUser(String email, String password) {
		Optional<Users> user = userRepository.findByEmailAndPassword(email, password);
		if(user.isPresent()) {
			return true;
		}else {
			return false;
		}
	
	}
}


