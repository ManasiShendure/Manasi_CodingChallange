package com.hexaware.cricket_management.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.hexaware.cricket_management.exception.PlayerNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(PlayerNotFoundException.class)
	public  ResponseEntity<String>   handlePlayerNotFoundExp(){
		
		return  new ResponseEntity<String>("Sorry! Player Not Found", HttpStatus.NOT_FOUND);
		
	}

}
