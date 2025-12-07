package com.example.schoolmangementonetoone.Controller;

import com.example.schoolmangementonetoone.ApiResponse.ApiResponse;
import com.example.schoolmangementonetoone.Model.Teacher;
import com.example.schoolmangementonetoone.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService teacherService;

    @GetMapping("/get")
    public List<Teacher> getAll() {
        return teacherService.getAll();
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid Teacher teacher) {
        teacherService.addTeacher(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody @Valid Teacher teacher) {
        teacherService.updateTeacher(id, teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher updated"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        teacherService.deleteTeacher(id);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher deleted"));
    }

    @GetMapping("/details/{id}")
    public Teacher getTeacherDetails(@PathVariable Integer id) {
        return teacherService.getTeacherDetails(id);
    }
}
