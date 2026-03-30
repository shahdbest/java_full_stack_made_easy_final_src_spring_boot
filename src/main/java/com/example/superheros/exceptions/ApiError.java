package com.example.superheros.exceptions;

import java.time.LocalDateTime;

public class ApiError {

	private String message;
	private int staus;
	private LocalDateTime timestamp;
	
	public ApiError() {
		// TODO Auto-generated constructor stub
	}

	public ApiError(String message, int staus, LocalDateTime timestamp) {
		super();
		this.message = message;
		this.staus = staus;
		this.timestamp = timestamp;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public int getStaus() {
		return staus;
	}

	public void setStaus(int staus) {
		this.staus = staus;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	@Override
	public String toString() {
		return "ApiError [message=" + message + ", staus=" + staus + ", timestamp=" + timestamp + "]";
	}
	
	
	
}
