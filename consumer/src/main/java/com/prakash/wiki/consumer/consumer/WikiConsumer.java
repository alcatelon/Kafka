package com.prakash.wiki.consumer.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class WikiConsumer {

    @KafkaListener(groupId = "myGroup", topics = "wikimedia-stream")
    public void consumeEvents(String msg){
        log.info(String.format("successfully read from wikimedia-stream topic : %s", msg));
    }
}
