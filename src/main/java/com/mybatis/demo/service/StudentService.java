package com.mybatis.demo.service;

import com.mybatis.demo.entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> findAll();

    Student findById(String id);

    void insert(Student student);

    void update(Student student);

    void delete(String id);
}
