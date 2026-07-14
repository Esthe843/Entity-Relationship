package com.java.spring.entityrelationships.entity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "addresses")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String street;
    private String city;
    private String state;
    private String country;

    /* @ManyToOne
     @JoinColumn(name = "customer_id")
     private Customer customer;*/
    @ManyToMany(mappedBy = "addresses")
    private List<Customer> customers;

}
