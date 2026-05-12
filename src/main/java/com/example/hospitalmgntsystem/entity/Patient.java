package com.example.hospitalmgntsystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private Integer age;
    private String gender;
    private String phoneNumber;

    @OneToMany(mappedBy = "patient",  cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    java.util.List<Appointment> appointments;
}
