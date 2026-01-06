package com.dyashin.complaintregistrationportal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dyashin.complaintregistrationportal.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Integer> {

	Optional<Admin> findByUserNameAndPassword(String userName, String password);
	Optional<Admin> findByUserName(String userName);
}
