package com.nt;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code =  HttpStatus.BAD_REQUEST,reason = "invalid id enterd")
public class InvalidIdException extends RuntimeException{
	
}
