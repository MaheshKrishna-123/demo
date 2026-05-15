package com.restapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class ApiController {

	//http://localhost:8080/greet
	
	@GetMapping("/greet")
	public String getGreet() {
		String str="Hello from RestController";
		return str;
	}
	
}
