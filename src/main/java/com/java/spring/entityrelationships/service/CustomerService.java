package com.java.spring.entityrelationships.service;

import com.java.spring.entityrelationships.dto.CustomerDto;
import com.java.spring.entityrelationships.model.SignupRequest;
import com.java.spring.entityrelationships.exceptions.CustomerExistsException;
import com.java.spring.entityrelationships.model.SignupRequest;

public interface CustomerService {

    CustomerDto save(SignupRequest signupRequest) throws CustomerExistsException;
}