package com.SB.Kafka.Service;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.SB.Kafka.Entity.Course;


@Service
public class CourseService {
	
	private String message;
	
	@KafkaListener(topics = "kafka", groupId = "course-group")
	public void consume(Course course) {
		message = course + "Received from Kafka";
	}

	public String getMessage() {
		// TODO Auto-generated method stub
		return message;
	}

}

