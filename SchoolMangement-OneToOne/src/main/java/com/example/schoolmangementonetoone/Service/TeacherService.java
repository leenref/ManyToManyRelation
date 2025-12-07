package com.example.schoolmangementonetoone.Service;

import com.example.schoolmangementonetoone.ApiResponse.ApiException;
import com.example.schoolmangementonetoone.Model.Teacher;
import com.example.schoolmangementonetoone.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {
    private final TeacherRepository teacherRepository;

    public List<Teacher> getAll() {
        return teacherRepository.findAll();
    }

    public void addTeacher(Teacher teacher) {
        teacherRepository.save(teacher);
    }

    public void updateTeacher(Integer id, Teacher teacher) {
        Teacher old = teacherRepository.findTeacherById(id);

        if (old == null) {
            throw new ApiException("Teacher not found");
        }

        old.setName(teacher.getName());
        old.setAge(teacher.getAge());
        old.setEmail(teacher.getEmail());
        old.setSalary(teacher.getSalary());

        teacherRepository.save(old);
    }

    public void deleteTeacher(Integer id) {
        Teacher teacher = teacherRepository.findTeacherById(id);
        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }

        teacherRepository.delete(teacher);
    }

    public Teacher getTeacherDetails(Integer id) {
        Teacher teacher = teacherRepository.findTeacherById(id);
        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }
        return teacher;
    }
}
