package com.example.schoolemangment_relation1.Repository;

import com.example.schoolemangment_relation1.Model.Student;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository <Student ,Integer> {

    Student findStudentById(Integer id);
}
