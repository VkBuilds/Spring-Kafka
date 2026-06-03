package com.SB.Kafka.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.SB.Kafka.Entity.Course;

@Service
public class CourseService {
	
	@Autowired
	private KafkaTemplate<String, Course> kafka;

	public String sendMessage(Course course) {
		// TODO Auto-generated method stub
		kafka.send("kafka", "Course", course);
		return "Course message sent to Kafka";
	}

}
