package com.example.tuwaiqexercise20.Service;

import com.example.tuwaiqexercise20.Api.ApiException;
import com.example.tuwaiqexercise20.Model.Teacher;
import com.example.tuwaiqexercise20.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public Teacher getTeacherById(Integer id) {
        Teacher teacher = teacherRepository.findTeacherById(id);

        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }

        return teacher;
    }

    public void addTeacher(Teacher teacher) {
        if (teacherRepository.findTeacherByEmail(teacher.getEmail()) != null) {
            throw new ApiException("Email already exists");
        }

        teacherRepository.save(teacher);
    }

    public void updateTeacher(Integer id, Teacher teacher) {
        Teacher oldTeacher = teacherRepository.getTeacherById(id);

        if (oldTeacher == null) {
            throw new ApiException("Teacher not found");
        }

        Teacher emailTeacher = teacherRepository.findTeacherByEmail(teacher.getEmail());

        if (emailTeacher != null && !emailTeacher.getId().equals(id)) {
            throw new ApiException("Email already exists");
        }

        oldTeacher.setName(teacher.getName());
        oldTeacher.setAge(teacher.getAge());
        oldTeacher.setEmail(teacher.getEmail());
        oldTeacher.setSalary(teacher.getSalary());

        teacherRepository.save(oldTeacher);
    }

    public void deleteTeacher(Integer id) {
        Teacher teacher = teacherRepository.getTeacherById(id);

        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }

        teacherRepository.delete(teacher);
    }
}
