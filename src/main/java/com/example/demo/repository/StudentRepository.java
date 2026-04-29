package com.example.demo.repository;

import com.example.demo.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {

    Student save(Student student);

    List<Student> findAll();

    Optional<Student> findById(Integer id);

    Student update(Integer id, Student student);

    boolean deleteById(Integer id);
}