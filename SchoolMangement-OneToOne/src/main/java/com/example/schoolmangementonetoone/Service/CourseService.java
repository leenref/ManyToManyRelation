package com.example.schoolmangementonetoone.Service;

import com.example.schoolmangementonetoone.ApiResponse.ApiException;
import com.example.schoolmangementonetoone.Model.Course;
import com.example.schoolmangementonetoone.Model.Student;
import com.example.schoolmangementonetoone.Repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;


    public List<Course> getAll(){
        return courseRepository.findAll();
    }

    public void addCourse(Course course){
        courseRepository.save(course);
    }

    public void updateCourse(Integer id, Course edit){
        Course course = courseRepository.findCourseById(id);
        if(course==null){
            throw new ApiException("course not found");
        }


        course.setName(edit.getName());
        courseRepository.save(course);
    }

    public void deleteCourse(Integer id){
        Course course = courseRepository.findCourseById(id);
        if(course==null){
            throw new ApiException("course not found");
        }

        courseRepository.delete(course);
    }

    public String getTeacherNameByCourseId(Integer courseId) {
        Course course = courseRepository.findCourseById(courseId);
        if (course == null) {
            throw new ApiException("Course not found");
        }

        if (course.getTeacher() == null) {
            throw new ApiException("Teacher not assigned to this course");
        }

        return course.getTeacher().getName();
    }

    public Set<Student> getStudentsByCourseId(Integer courseId) {
        Course course = courseRepository.findCourseById(courseId);

        if (course == null) {
            throw new ApiException("Course not found");
        }

        return course.getStudent();
    }



}
