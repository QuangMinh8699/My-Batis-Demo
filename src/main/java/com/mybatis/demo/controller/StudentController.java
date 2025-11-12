package com.mybatis.demo.controller;

import com.mybatis.demo.entity.Student;
import com.mybatis.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService service;

    @Autowired
    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Student> getAll() {
        return service.findAll();
    }

    @GetMapping("/find-by-id/{id}")
    public Student getById(@PathVariable String id) {
        return service.findById(id);
    }

    @PostMapping("/create")
    public String create(@RequestBody Student Student) {
        service.insert(Student);
        return "Student created successfully!";
    }

    @PutMapping("/update/{id}")
    public String update(@PathVariable String id, @RequestBody Student Student) {
        Student.setId(id);
        service.update(Student);
        return "Student updated successfully!";
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable String id) {
        service.delete(id);
        return "Student deleted successfully!";
    }
}
