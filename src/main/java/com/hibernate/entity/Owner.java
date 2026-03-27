package com.hibernate.entity;

import com.hibernate.enums.Gender;
import com.hibernate.enums.PetType;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;

import java.time.LocalDate;

public class Owner {
    @Id
    private int id;
    @Column(name="first_name",nullable = false)
    private String firstname;
    private String lastname;
    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;
    private String city;
    private String state;
    private String mobileNumber;
    private String emailId;
    private int petId;
    private String petName;
    private LocalDate petBirthDate;
    private Gender petGender;
    private PetType petType;

}
