package com.example.schoolemangment_relation1.Controller;

import com.example.schoolemangment_relation1.API.ApiResponse;
import com.example.schoolemangment_relation1.Model.Course;
import com.example.schoolemangment_relation1.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllCourse(){
        return ResponseEntity.status(200).body(courseService.getAllCourse());
    }

    @PostMapping("/add/{teacher_id}")
    public ResponseEntity<?> addCourse(@PathVariable Integer teacher_id , @RequestBody @Valid Course course){

        courseService.addCourse(teacher_id, course);
        return ResponseEntity.status(200).body(new ApiResponse("The Course added successfully"));

    }

    @PutMapping("/update/{course_id}")
    public ResponseEntity<?> updateCourse(@PathVariable Integer course_id , @RequestBody @Valid Course course){

        courseService.updateCourse(course_id, course);
        return ResponseEntity.status(200).body(new ApiResponse("The Course updated successfully"));

    }

    @DeleteMapping("/delete/{course_id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer course_id){

        courseService.delete(course_id);
        return ResponseEntity.status(200).body(new ApiResponse("The Course deleted successfully"));

    }


    @GetMapping("/getNameOfTeacher/{courseId}")
    public ResponseEntity<?> getTeacherForCourse(@PathVariable Integer courseId) {
        return ResponseEntity.ok(courseService.getTeacherNameByCourseId(courseId));
    }



    @PostMapping("/addCourseToStudent/{course_Id}/toStudent/{student_id}")
    public ResponseEntity<?> addCourseToStudent(@PathVariable Integer course_Id , @PathVariable Integer student_id) {
        courseService.addCourseToStudent(course_Id, student_id);
        return ResponseEntity.status(200).body(new ApiResponse("The Course is add to the Student successfully"));
    }

    @GetMapping("/getStudentsByCourseId/{course_id}")
    public ResponseEntity<?> getStudentsByCourseId(@PathVariable Integer course_id) {
        return ResponseEntity.ok().body(courseService.getStudentsByCourseId(course_id));
    }


}
