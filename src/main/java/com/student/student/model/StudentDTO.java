package com.student.student.model;

import jakarta.validation.constraints.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class StudentDTO {

    @NotNull(message = "first name cannot be null")
    @Size(min = 2,max = 15,message = "first name should have max 15 characters")
    @Pattern(regexp = "^[A-Za-z ]+$",message = "first name cannot contain special character")
    String firstName;

    String lastName;

    @Min(value = 1,message = "roll no. must be greater than zero")
    Integer rollNo;

    @Email(message = "Invalid Email")
    String email;
}