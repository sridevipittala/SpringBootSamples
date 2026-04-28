package com.customerapi.exceptions;

public class AppCustomException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	public AppCustomException(String message)
	{
		super(message);
		
	}
	

}
