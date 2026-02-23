package com.jtc.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestMessage {
	
	@GetMapping("/")
	public ResponseEntity<?> getMsg(){
		return new ResponseEntity<>("Welcome to AshokIt Hydrabad", HttpStatus.OK);
	}
	
	@GetMapping("/greet")
	public ResponseEntity<?> getGreet(){
		return new ResponseEntity<>("Welcome to Jtc Noida", HttpStatus.OK);
	}

}
