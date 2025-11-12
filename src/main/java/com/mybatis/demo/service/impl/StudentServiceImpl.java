package com.mybatis.demo.service.impl;

import com.mybatis.demo.entity.Student;
import com.mybatis.demo.mapper.StudentMapper;
import com.mybatis.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentMapper studentMapper;

    @Autowired
    public StudentServiceImpl(StudentMapper studentMapper) {
        this.studentMapper = studentMapper;
    }

    @Override
    public List<Student> findAll() {
        return studentMapper.findAll();
    }

    @Override
    public Student findById(String id) {
        return studentMapper.findById(id);
    }

    @Override
    public void insert(Student student) {
        student.setId(UUID.randomUUID().toString());
        studentMapper.insert(student);
    }

    @Override
    public void update(Student student) {
        studentMapper.update(student);
    }

    @Override
    public void delete(String id) {
        studentMapper.delete(id);
    }
}
