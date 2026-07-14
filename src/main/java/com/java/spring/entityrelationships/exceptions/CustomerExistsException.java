package com.java.spring.entityrelationships.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.CONFLICT, reason = "Customer already exists")
public class CustomerExistsException extends RuntimeException{

    public CustomerExistsException(String message) {
        super(message);
    }
}
