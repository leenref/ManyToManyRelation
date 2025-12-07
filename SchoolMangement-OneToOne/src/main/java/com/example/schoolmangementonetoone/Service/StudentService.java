package com.example.schoolmangementonetoone.Service;


import com.example.schoolmangementonetoone.ApiResponse.ApiException;
import com.example.schoolmangementonetoone.Model.Course;
import com.example.schoolmangementonetoone.Model.Student;
import com.example.schoolmangementonetoone.Repository.CourseRepository;
import com.example.schoolmangementonetoone.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    public void addStudent(Student student) {
        studentRepository.save(student);
    }

    public void updateStudent(Integer id, Student student) {
        Student old = studentRepository.findStudentById(id);

        if (old == null) {
            throw new ApiException("Student not found");
        }

        old.setName(student.getName());
        old.setAge(student.getAge());
        old.setMajor(student.getMajor());

        studentRepository.save(old);
    }

    public void deleteStudent(Integer id) {
        Student student = studentRepository.findStudentById(id);
        if (student == null) {
            throw new ApiException("Student not found");
        }

        studentRepository.delete(student);
    }



    public void addCourseToStudent(Integer studentId, Integer courseId) {
        Student student = studentRepository.findStudentById(studentId);
        if (student == null) {
            throw new ApiException("Student not found");
        }

        Course course = courseRepository.findCourseById(courseId);
        if (course == null) {
            throw new ApiException("Course not found");
        }

        student.getCourse().add(course);
        course.getStudent().add(student);
        studentRepository.save(student);
        courseRepository.save(course);
    }

    public void changeStudentMajor(Integer id, String major) {
        Student student = studentRepository.findStudentById(id);

        if (student == null) {
            throw new ApiException("Student not found");
        }

        student.setMajor(major);
        student.getCourse().clear();
        studentRepository.save(student);
    }


}
