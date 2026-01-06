package com.dyashin.complaintregistrationportal.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(AdminNotFoundException.class)
	public ResponseEntity<?> handleAdminNotFound(AdminNotFoundException e){
		return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	}
	
	 @ExceptionHandler(UserNotFoundException.class)
	    public ResponseEntity<String> handleUserNotFound(UserNotFoundException e) {
		 return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	    }
	 
	  @ExceptionHandler(ComplaintNotFoundException.class)
	    public ResponseEntity<String> handleComplaintNotFound(ComplaintNotFoundException e) {
			 return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	    }
	  
	  @ExceptionHandler(Exception.class)
	  public ResponseEntity<?> HanfleGeneralException(Exception e){
		  return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
	  }
	  
	  @ExceptionHandler(MethodArgumentNotValidException.class)
	  public ResponseEntity<Map<String, String>> handleValidationErrors(
	          MethodArgumentNotValidException ex) {

	      Map<String, String> errors = new HashMap<>();

	      ex.getBindingResult().getFieldErrors().forEach(error ->
	          errors.put(error.getField(), error.getDefaultMessage())
	      );

	      return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
	  }
	 
	 
} 


