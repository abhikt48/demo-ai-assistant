package com.enterprisecodelabs.demo.ai.assistant.integration.kafka.controller;

import com.enterprisecodelabs.demo.ai.assistant.integration.kafka.service.KafkaProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/kafka")
public class KafkaController {

    private KafkaProducer kafkaProducer;

    public KafkaController(KafkaProducer kafkaProducer){
        this.kafkaProducer = kafkaProducer;
    }

    @PostMapping("/publish")
    public CompletableFuture<String> publish(@RequestBody String message){
        return kafkaProducer.sendMessage(message)
                .thenApply(result ->
                        "Public to Partition:" + result.getRecordMetadata().partition()
                        + ", offset :"
                        + result.getRecordMetadata().offset());
    }
}
