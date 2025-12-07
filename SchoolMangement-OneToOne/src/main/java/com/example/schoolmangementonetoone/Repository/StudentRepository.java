package com.example.schoolmangementonetoone.Repository;

import com.example.schoolmangementonetoone.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Integer> {
    Student findStudentById(Integer id);
}
