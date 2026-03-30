package com.example.superheros.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException notFoundException){
		ApiError apiError=new ApiError
				(notFoundException.getMessage(), HttpStatus.NOT_FOUND.value(), LocalDateTime.now());
		
		return new ResponseEntity<ApiError>(apiError,HttpStatus.NOT_FOUND);
	}
	
}
