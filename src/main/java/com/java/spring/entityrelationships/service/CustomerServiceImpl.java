package com.java.spring.entityrelationships.service;

import com.java.spring.entityrelationships.dto.CustomerDto;
import com.java.spring.entityrelationships.model.SignupRequest;
import com.java.spring.entityrelationships.entity.Address;
import com.java.spring.entityrelationships.entity.Customer;
import com.java.spring.entityrelationships.exceptions.CustomerExistsException;
import com.java.spring.entityrelationships.repository.AddressRepository;
import com.java.spring.entityrelationships.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final AddressRepository addressRepository;
    private final ModelMapper modelMapper;

    @Override
    public CustomerDto save(SignupRequest signupRequest) throws CustomerExistsException {

        // 1. Check whether customer already exists
        log.info("{} signupRequest {}", getClass().getSimpleName(), signupRequest);

        customerRepository.findByEmail(signupRequest.getEmail())
                .ifPresent(customer -> {
                    throw new CustomerExistsException("Customer already exists");
                });

        // 2. Convert SignupRequest DTO to Customer Entity
        Customer customer = modelMapper.map(signupRequest, Customer.class);

        // 3. Handle existing and new addresses
        List<Address> addresses = customer.getAddresses()
                .stream()
                .map(address -> {
                    if (address.getId() != null) {
                        return addressRepository.findById(address.getId())
                                .orElseThrow();
                    }

                    return address;
                })
                .toList();

        customer.setAddresses(addresses);
        customer.setCreatedDate(LocalDateTime.now());

        log.info("Saving customer {}", customer);

        Customer savedCustomer = customerRepository.save(customer);

        log.info("Saved customer {}", savedCustomer);

        // 4. Convert Entity back to DTO
        CustomerDto customerDto = modelMapper.map(savedCustomer, CustomerDto.class);

        log.info("CustomerDto {}", customerDto);

        return customerDto;
    }

    }