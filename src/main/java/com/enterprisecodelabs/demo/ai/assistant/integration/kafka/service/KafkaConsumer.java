package com.enterprisecodelabs.demo.ai.assistant.integration.kafka.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    @KafkaListener(
            topics = "orders",
            groupId = "orders-consumer-group"
    )
    public void consume(String message){
        System.out.println("Received Kafka Message: " + message);
    }
}
