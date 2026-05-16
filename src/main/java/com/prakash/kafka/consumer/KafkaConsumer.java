package com.prakash.kafka.consumer;

import com.prakash.kafka.model.Student;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaConsumer {

    //@KafkaListener(groupId = "myGroup", topics = "prakash")
    public void readMessage(String msg){
        log.info(String.format("read the message successfully : %s", msg));
    }

    @KafkaListener(groupId = "myGroup", topics = "prakash")
    public void consumeMessage(Student student){
        log.info(String.format("read the message successfully : %s", student.toString()));
    }

}
