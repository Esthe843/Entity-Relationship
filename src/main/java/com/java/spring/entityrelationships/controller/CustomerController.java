package com.java.spring.entityrelationships.controller;

import com.java.spring.entityrelationships.dto.CustomerDto;
import com.java.spring.entityrelationships.model.SignupRequest;
import com.java.spring.entityrelationships.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<CustomerDto> save(@RequestBody SignupRequest signupRequest) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(customerService.save(signupRequest));
    }
}