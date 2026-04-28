package com.customerapi.exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;



import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ErrorResponse handleValidationErrors(MethodArgumentNotValidException exception, HttpServletRequest request) {

		Map<String, String> errors = new HashMap<>();
		exception.getBindingResult().getFieldErrors()
				.forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
		return new ErrorResponse(LocalDateTime.now(), "Validatin Error", "Bad Request", HttpStatus.BAD_REQUEST.value(),
				errors);

	}

	@ExceptionHandler(AppCustomException.class)
	@ResponseStatus(HttpStatus.NOT_ACCEPTABLE)
	public ErrorResponse handleCustomExceptio(AppCustomException exception, HttpServletRequest request) {

		Map<String, String> errors = new HashMap<>();
		return new ErrorResponse(LocalDateTime.now(), "Wrong Data", "NOT_ACCEPTABLE", HttpStatus.NOT_ACCEPTABLE.value(),
				null);

	}

	@ExceptionHandler(Exception.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public ErrorResponse handleGlobalError(Exception exception, HttpServletRequest request) {

		Map<String, String> errors = new HashMap<>();
		return new ErrorResponse(LocalDateTime.now(), "Internal Server Error", "Bad Request",
				HttpStatus.INTERNAL_SERVER_ERROR.value(), null);

	}

}
