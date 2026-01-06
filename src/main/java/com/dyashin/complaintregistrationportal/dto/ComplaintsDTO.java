package com.dyashin.complaintregistrationportal.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ComplaintsDTO {
	private int complaintId;
	@NotBlank(message = "Complaint title cannot be empty")
	private String title;
	@NotBlank(message = "Complaint description cannot be empty")
	private String description;
	private String status;
	private String adminComment;
	private LocalDateTime createdAt;
	private LocalDateTime updateAt;
}
