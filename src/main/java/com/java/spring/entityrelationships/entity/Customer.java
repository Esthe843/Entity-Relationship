package com.java.spring.entityrelationships.entity;

import com.java.spring.entityrelationships.enums.Gender;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String email;
    private String password;
    private String phone;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    /*
    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL)
    private Address address;
    */

    /*
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private List<Address> addresses;
    */

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "customer_addresses",
            joinColumns = @JoinColumn(name = "customer_id"),
            inverseJoinColumns = @JoinColumn(name = "address_id")
    )
    private List<Address> addresses;
}