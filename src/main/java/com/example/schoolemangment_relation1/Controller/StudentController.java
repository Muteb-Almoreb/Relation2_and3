package com.example.schoolemangment_relation1.Controller;

import com.example.schoolemangment_relation1.API.ApiResponse;
import com.example.schoolemangment_relation1.Model.Student;
import com.example.schoolemangment_relation1.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {


    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllStudents() {
        return ResponseEntity.ok().body(studentService.getAllStudent());
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid Student student) {
        studentService.addStudent(student);
        return ResponseEntity.ok().body(new ApiResponse("The Student is added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody @Valid Student student) {
        studentService.updateStudent(id, student);
        return ResponseEntity.ok().body(new ApiResponse("The Student is updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        studentService.delete(id);
        return ResponseEntity.ok().body(new ApiResponse("The Student is deleted successfully"));
    }

    @PutMapping("/changeMajor/{student_id}/{major}")
    public ResponseEntity<?> changeMajor(@PathVariable Integer student_id, @PathVariable String major) {
        studentService.changeMajorAndDropAllCourses(student_id, major);
        return ResponseEntity.ok().body(new ApiResponse("Student major updated and dropped from all courses"));
    }



}
