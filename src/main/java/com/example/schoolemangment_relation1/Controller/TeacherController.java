package com.example.schoolemangment_relation1.Controller;

import com.example.schoolemangment_relation1.API.ApiResponse;
import com.example.schoolemangment_relation1.Model.Teacher;
import com.example.schoolemangment_relation1.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {


    private final TeacherService teacherService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllTeacher(){
        return ResponseEntity.ok().body(teacherService.gelAllTeacher());
    }


    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid Teacher teacher){

        teacherService.addTeacher(teacher);
        return ResponseEntity.ok().body(new ApiResponse("The Teacher is added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable Integer id , @RequestBody @Valid Teacher teacher){

        teacherService.updateTeacher(id , teacher);
        return ResponseEntity.ok().body(new ApiResponse("The Teacher is updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable Integer id){

        teacherService.deleteTeacher(id);
        return ResponseEntity.ok().body(new ApiResponse("The Teacher is deleted successfully"));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getTeacherById(@PathVariable Integer id) {
        return ResponseEntity.ok(teacherService.getTeacherById(id));
    }


}
