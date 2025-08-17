package com.example.schoolemangment_relation1.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "The Name must not be empty")
    @Column(columnDefinition = "varchar (50) not null")
    private String name;


    @NotNull(message = "The Age must not be null")
    @Column(columnDefinition = "int not null")
    private Integer age;


    @NotEmpty(message = "The Major must not be empty")
    @Column(columnDefinition = "varchar (150) not null")
    private String major;



    @ManyToMany(mappedBy = "students")
    private Set<Course> courses;
}
