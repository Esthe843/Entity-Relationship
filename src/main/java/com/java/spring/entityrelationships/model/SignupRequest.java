package com.java.spring.entityrelationships.model;

import com.java.spring.entityrelationships.entity.Address;
import com.java.spring.entityrelationships.enums.Gender;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class SignupRequest {

    private String name;
    private String email;
    private String password;
    private String phone;
    private Gender gender;
    private List<Address> addresses;
}