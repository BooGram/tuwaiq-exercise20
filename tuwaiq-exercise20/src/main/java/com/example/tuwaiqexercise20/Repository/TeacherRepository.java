package com.example.tuwaiqexercise20.Repository;

import com.example.tuwaiqexercise20.Model.Address;
import com.example.tuwaiqexercise20.Model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Integer> {

    Teacher getTeacherById(Integer id);

    Teacher findTeacherById(Integer id);

    Teacher findTeacherByEmail(String email);
}
