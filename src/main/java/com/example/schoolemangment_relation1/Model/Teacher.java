package com.example.schoolemangment_relation1.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Teacher {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "The name must not be empty")
    @Column(columnDefinition = "varchar(20) not null")
    @Size(min = 3 , message = "The Name must be grater than 3 char")
    private String name;

    @NotNull(message = "The Age must not be null")
    @Column(columnDefinition = "int not null")
    private Integer age;

    @NotEmpty(message ="The Email must not be null" )
    @Email
    @Column(columnDefinition = "varchar(150) not null")
    private String email;


    @NotNull(message = "The Salary must not be null")
    @Column(columnDefinition = "int not null")
    private Integer salary;


    @OneToOne(cascade = CascadeType.ALL , mappedBy = "teacher")
    @PrimaryKeyJoinColumn
    private Address address;


    @OneToMany(cascade = CascadeType.ALL , mappedBy = "teacher")
    private Set<Course> courses;
}
