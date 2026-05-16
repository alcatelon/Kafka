package com.prakash.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;

@Configuration
public class KafkaConfig {


    @Bean
    public NewTopic prakTopic(){
        return TopicBuilder
                .name("prakash")
                .build();
    }
}
