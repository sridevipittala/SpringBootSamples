package com.customerapi.exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class ErrorResponse {
	
	private LocalDateTime timeStamp;
	private String message;
	private String error;
	private int status;
	private Map<String,String> validationErrors=new HashMap<>();
	
	public ErrorResponse(LocalDateTime timeStamp, String message, String error, int status,
			Map<String, String> validationErrors) {
		super();
		this.timeStamp = timeStamp;
		this.message = message;
		this.error = error;
		this.status = status;
		this.validationErrors = validationErrors;
	}

	public LocalDateTime getTimeStamp() {
		return timeStamp;
	}

	public String getMessage() {
		return message;
	}

	public String getError() {
		return error;
	}

	public int getStatus() {
		return status;
	}

	public Map<String, String> getValidationErrors() {
		return validationErrors;
	}
	
	
}
