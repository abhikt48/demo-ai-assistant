package com.enterprisecodelabs.demo.ai.assistant.integration.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    public NewTopic orderTopic(){
       return TopicBuilder.name("orders")
                .partitions(3)
                .replicas(1)
                .build();
    }
}
