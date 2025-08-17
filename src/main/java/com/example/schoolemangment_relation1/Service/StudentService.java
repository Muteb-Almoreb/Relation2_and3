package com.example.schoolemangment_relation1.Service;

import com.example.schoolemangment_relation1.API.ApiException;
import com.example.schoolemangment_relation1.Model.Course;
import com.example.schoolemangment_relation1.Model.Student;
import com.example.schoolemangment_relation1.Repository.CourseRepository;
import com.example.schoolemangment_relation1.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    private final CourseRepository courseRepository;


    public List<Student> getAllStudent() {
        return studentRepository.findAll();
    }

    public void addStudent(Student student) {
        studentRepository.save(student);
    }

    public void updateStudent(Integer student_id, Student student) {

        Student oldStudent = studentRepository.findStudentById(student_id);
        if (oldStudent == null) {
            throw new ApiException("The Student not found");
        }


        oldStudent.setName(student.getName());
        oldStudent.setAge(student.getAge());
        oldStudent.setMajor(student.getMajor());
        oldStudent.setCourses(student.getCourses());

        studentRepository.save(oldStudent);

    }

    public void delete(Integer student_id) {
        Student student = studentRepository.findStudentById(student_id);

        if (student == null) {
            throw new ApiException("The Student not found");
        }

        studentRepository.delete(student);
    }




    public void changeMajorAndDropAllCourses(Integer student_id, String newMajor) {
        Student student = studentRepository.findStudentById(student_id);
        if (student == null) {
            throw new ApiException("Student not found");
        }



        List<Course> courses = courseRepository.findAll();



            for (Course c : courses) {

                c.getStudents().remove(student);
                courseRepository.save(c);
            }
            student.getCourses().clear();

        student.setMajor(newMajor);
        studentRepository.save(student);
        }


    }





