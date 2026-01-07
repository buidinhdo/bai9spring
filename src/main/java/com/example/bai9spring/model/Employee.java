package com.example.bai9spring.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tbl_employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private double salary;
    private String email;

    // Getter & Setter
}
