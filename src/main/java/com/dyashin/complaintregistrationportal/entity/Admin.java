package com.dyashin.complaintregistrationportal.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name="admin")
public class Admin {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int AdminId;
	@Column(name="user_name")
	private String userName;
	@Column(name="password")
	private String password;
	
	@OneToMany(mappedBy="admin",cascade=CascadeType.ALL)
	private List<Complaints> complaints;
	


}
