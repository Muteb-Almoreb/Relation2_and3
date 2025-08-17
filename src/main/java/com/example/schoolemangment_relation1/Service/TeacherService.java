package com.example.schoolemangment_relation1.Service;

import com.example.schoolemangment_relation1.API.ApiException;
import com.example.schoolemangment_relation1.API.ApiResponse;
import com.example.schoolemangment_relation1.Model.Teacher;
import com.example.schoolemangment_relation1.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {


    private final TeacherRepository teacherRepository;

    public List<Teacher> gelAllTeacher(){

       return teacherRepository.findAll();
    }

    public void addTeacher(Teacher teacher){

        teacherRepository.save(teacher);
        }

        public void updateTeacher(Integer id ,Teacher teacher){

        Teacher oldTeacher= teacherRepository.findTeacherById(id);

        if(oldTeacher==null){
            throw new ApiException("The Teacher not found");
        }

        oldTeacher.setAge(teacher.getAge());
        oldTeacher.setName(teacher.getName());
        oldTeacher.setEmail(teacher.getEmail());
        oldTeacher.setSalary(teacher.getSalary());

        teacherRepository.save(oldTeacher);

        }

        public void deleteTeacher(Integer id){

        Teacher teacher = teacherRepository.findTeacherById(id);
        if(teacher==null){
            throw new ApiException("The Teacher not found");
        }

        teacherRepository.delete(teacher);
        }


    public Teacher getTeacherById(Integer id) {
        Teacher teacher = teacherRepository.findTeacherById(id);
        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }
        return teacher;
    }



}
