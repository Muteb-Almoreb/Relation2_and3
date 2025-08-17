package com.example.schoolemangment_relation1.Repository;

import com.example.schoolemangment_relation1.Model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository <Course ,Integer> {

    Course findCourseById(Integer id);
}
