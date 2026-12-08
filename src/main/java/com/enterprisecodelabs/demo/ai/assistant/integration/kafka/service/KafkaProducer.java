package com.enterprisecodelabs.demo.ai.assistant.integration.kafka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class KafkaProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }

    public CompletableFuture<SendResult<String,String>> sendMessage(String message){
        return kafkaTemplate.send("orders",
                UUID.randomUUID().toString(),
                message);
    }

}
