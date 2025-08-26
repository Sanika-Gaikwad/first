package com.nt;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import lombok.val;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ResponseStatus(code = HttpStatus.BAD_REQUEST,reason = "invalid data")
	@ExceptionHandler(value = NullPointerException.class)
	public void nullpointerHandler() {
		System.out.println("object missing");
	}
}
