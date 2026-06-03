package com.SB.Kafka.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SB.Kafka.Service.CourseService;

@RestController
public class CourseController {
	
	@Autowired
	private CourseService service;
	
	@GetMapping("/getCourse")
	public ResponseEntity<String> getCourse(){
		
		String response = service.getMessage();
		return new ResponseEntity<String>(response, HttpStatus.OK);
	}

}
