package com.dyashin.complaintregistrationportal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

public class AdminDTO {
	private int AdminId;
	@NotBlank(message = "Name is required")
	private String userName;
	@Size(min = 8, message = "Password must be at least 8 characters")
	@NotBlank(message = "Password is required")
	private String password;

}
