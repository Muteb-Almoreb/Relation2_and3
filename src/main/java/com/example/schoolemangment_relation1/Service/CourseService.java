package com.example.schoolemangment_relation1.Service;

import com.example.schoolemangment_relation1.API.ApiException;
import com.example.schoolemangment_relation1.DTO.TeacherDTO;
import com.example.schoolemangment_relation1.Model.Course;
import com.example.schoolemangment_relation1.Model.Student;
import com.example.schoolemangment_relation1.Model.Teacher;
import com.example.schoolemangment_relation1.Repository.CourseRepository;
import com.example.schoolemangment_relation1.Repository.StudentRepository;
import com.example.schoolemangment_relation1.Repository.TeacherRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    private final StudentRepository studentRepository;

    public List<Course> getAllCourse(){
      return courseRepository.findAll();
    }

    public void addCourse(Course course){


    }

    public void addCourse(Integer teacher_id , Course course){
        Teacher teacher= teacherRepository.findTeacherById(teacher_id);

        if(teacher==null){
            throw new ApiException("Teacher not fond");
        }


        course.setTeacher(teacher);

        courseRepository.save(course);
    }



    public void updateCourse(Integer course_id , Course course){
        Course oldCourse = courseRepository.findCourseById(course_id);
        if(oldCourse==null){
            throw new ApiException("The Course Not Found");
        }
        oldCourse.setName(course.getName());
        courseRepository.save(oldCourse);
    }


    public void delete(Integer id){
        Course course = courseRepository.findCourseById(id);
        if(course==null){
            throw new ApiException("The Course Not Found");
        }

        courseRepository.delete(course);
    }


    public TeacherDTO getTeacherNameByCourseId(Integer course_id){
        Course course = courseRepository.findCourseById(course_id);

        if(course==null){
            throw new ApiException("Course not found");
        }

        Teacher teacher= course.getTeacher();

        if(teacher==null){
            throw new ApiException("Teacher not found");
        }

        return new TeacherDTO(teacher.getName());



    }



    public void addCourseToStudent(Integer course_id , Integer student_id){
        Course course= courseRepository.findCourseById(course_id);

        Student student = studentRepository.findStudentById(student_id);

        if(course==null || student==null){
            throw new ApiException("course or student not found");

        }

        course.getStudents().add(student);
        student.getCourses().add(course);

        courseRepository.save(course);
        studentRepository.save(student);
    }

    public List<Student> getStudentsByCourseId(Integer courseId) {
        Course course = courseRepository.findCourseById(courseId);
        if (course == null) {
            throw new ApiException("Course not found");
        }
        return new ArrayList<>(course.getStudents());
    }


}
