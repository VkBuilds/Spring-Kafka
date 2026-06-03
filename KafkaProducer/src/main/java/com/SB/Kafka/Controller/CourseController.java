package com.SB.Kafka.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.SB.Kafka.Entity.Course;
import com.SB.Kafka.Service.CourseService;

@RestController
public class CourseController {
	
	@Autowired
	private CourseService service;
	
	@PostMapping("/addCourse")
	public ResponseEntity<String> addCourse(@RequestBody Course course){
		
		String response = service.sendMessage(course);
		return new ResponseEntity<String>(response, HttpStatus.OK);
	}

}
