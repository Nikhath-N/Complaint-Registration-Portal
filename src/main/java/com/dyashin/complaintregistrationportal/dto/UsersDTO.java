package com.dyashin.complaintregistrationportal.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UsersDTO {
	private int userId;

	@NotBlank(message = "Name is required")
	private String name;
	@Email(message = "Invalid email format")
	@NotBlank(message = "Email is required")
	private String email;
	@Size(min = 8, message = "Password must be at least 8 characters")
	@NotBlank(message = "Password is required")
	private String password;
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid phone number")
	private String phone;
	private LocalDateTime createdAt;
    private String role;
}
