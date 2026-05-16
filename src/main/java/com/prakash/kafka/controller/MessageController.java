package com.prakash.kafka.controller;

import com.prakash.kafka.model.Student;
import com.prakash.kafka.producer.KafkaJsonProducer;
import com.prakash.kafka.producer.KafkaProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/messages")
@RequiredArgsConstructor
public class MessageController {

    private final KafkaProducer kafkaProducer;
    private final KafkaJsonProducer kafkaJsonProducer;

//    @PostMapping
//    public ResponseEntity<String> sendMessage(
//            @RequestBody String msg
//    ) {
//        kafkaProducer.sendMessage(msg);
//        return ResponseEntity.ok("message queued successfully");
//    }

    @PostMapping
    public ResponseEntity<String> sendJsonMessage(
            @RequestBody Student student
    ) {
        kafkaJsonProducer.sendMessage(student);
        return ResponseEntity.ok("message queued successfully");
    }

}
