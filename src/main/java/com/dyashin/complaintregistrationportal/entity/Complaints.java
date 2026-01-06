package com.dyashin.complaintregistrationportal.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
@Setter
@Getter
@Entity
@Table(name="complaints")
public class Complaints {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int complaintId;
	@Column(name="title")
	private String title;
	@Column(name="description")
	private String description;
	@Column(name="status")
	private String status;
	@Column (name="Admin_comment")
	private String adminComment;
	@Column(name="created_at")
	@CreationTimestamp
	private LocalDateTime createdAt;
	@Column(name="updated_at")
	@UpdateTimestamp
	private LocalDateTime updateAt;

	
	@ManyToOne
	@JoinColumn(name="users_id", nullable=false)
	private Users users;
	
	
	@ManyToOne
	@JoinColumn(name="admin_id")
	private Admin admin;
	
//    @OneToOne(cascade = CascadeType.ALL)
//    @JoinColumn(name = "status_id")
//    private ComplaintStatus complaintStatus;
//    
//    @OneToMany(mappedBy="complaints",cascade=CascadeType.ALL)
//    private List<AdminComments> adminComments;
//	
}
