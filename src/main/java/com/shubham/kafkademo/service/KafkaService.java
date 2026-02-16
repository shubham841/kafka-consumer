package com.shubham.kafkademo.service;

import com.shubham.kafkademo.model.Course;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

   private String message;

    @KafkaListener(topics = "teusko", groupId = "telusko-group")
    public void consume(Course course){
        if (course != null) {
            message = "Got the data from the kafka topic successfully! Course: " + course.toString();
        } else {
            message = "Received null course object";
        }
        System.out.println(message);

    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
