package com.dyashin.complaintregistrationportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dyashin.complaintregistrationportal.entity.Complaints;

public interface ComplaintsRepository extends JpaRepository<Complaints,Integer> {

    List<Complaints> findByUsers_UserId(int userId);
}
