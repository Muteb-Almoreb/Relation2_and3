package com.example.schoolemangment_relation1.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "The Name must not be empty")
    @Column(columnDefinition = "varchar (50) not null")
    private String name;



    @ManyToOne
    @JsonIgnore
    private Teacher teacher;



    @ManyToMany
    @JsonIgnore
    private Set<Student> students;


}
