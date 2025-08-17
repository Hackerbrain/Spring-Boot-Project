package com.student.student.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="Student")
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private int rollNo;
    private String email;
}
