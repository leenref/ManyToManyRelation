package com.example.schoolmangementonetoone.Controller;

import com.example.schoolmangementonetoone.ApiResponse.ApiResponse;
import com.example.schoolmangementonetoone.Model.Student;
import com.example.schoolmangementonetoone.Model.Teacher;
import com.example.schoolmangementonetoone.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/get")
    public List<Student> getAll() {
        return studentService.getAll();
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid Student student) {
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("Student added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody @Valid Student student ) {
        studentService.updateStudent(id, student);
        return ResponseEntity.status(200).body(new ApiResponse("Student updated"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        studentService.deleteStudent(id);
        return ResponseEntity.status(200).body(new ApiResponse("Student deleted"));
    }


    @PutMapping("/add-course/{studentId}/{courseId}")
    public ResponseEntity<?> addCourseToStudent(@PathVariable Integer studentId, @PathVariable Integer courseId) {
        studentService.addCourseToStudent(studentId, courseId);
        return ResponseEntity.status(200).body("Course added to student");
    }


    @PutMapping("/changeMajor/{id}/{major}")
    public ResponseEntity<?> changeStudentMajor(@PathVariable Integer id, @PathVariable String major) {
        studentService.changeStudentMajor(id, major);
        return ResponseEntity.status(200).body("Student major changed");
    }

}
