package com.enterprisecodelabs.demo.ai.assistant.exception;

public class BusinessException
        extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }
}