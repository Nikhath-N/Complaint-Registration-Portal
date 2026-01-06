package com.dyashin.complaintregistrationportal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dyashin.complaintregistrationportal.entity.Users;

public interface UserRepository extends JpaRepository<Users, Integer> {
	
	Optional<Users> findByEmailAndPassword(String email, String password);
	Optional<Users> findByEmail(String email);

}
