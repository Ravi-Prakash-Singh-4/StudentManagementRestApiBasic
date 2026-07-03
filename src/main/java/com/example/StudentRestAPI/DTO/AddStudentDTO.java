package com.example.StudentRestAPI.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AddStudentDTO {

    @NotBlank(message = "Name is Required")
    @Size(min = 3 , max = 30 , message = "Name should be greater than 3 and less than 30 character")
    private String name;

    @Email
    @NotBlank(message = "Email is Required")
    private String email;

    @Positive(message = "Should be positive integer only")
    private int age;
    private String fatherName;
    private String address;
}
