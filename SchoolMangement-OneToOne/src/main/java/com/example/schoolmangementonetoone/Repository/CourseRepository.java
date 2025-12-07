package com.example.schoolmangementonetoone.Repository;

import com.example.schoolmangementonetoone.Model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Integer> {
    Course findCourseById(Integer id);
}
