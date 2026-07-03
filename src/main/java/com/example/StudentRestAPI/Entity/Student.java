package com.example.StudentRestAPI.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(length = 30)
    private String name;

    @Column(name = "Father Name")
    private String fatherName;

    @Column(unique = true , name = "Student Email")
    private String email;

    private  int age;

    private String address;

}
