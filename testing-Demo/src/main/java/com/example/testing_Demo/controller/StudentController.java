package com.example.testing_Demo.controller;

import com.example.testing_Demo.entity.Student;
import com.example.testing_Demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {


    @Autowired
    public StudentService studentService;

    @GetMapping("/All")
    public List<Student> getall() {
        return studentService.getAll();
    }

    public Student create(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    @GetMapping("/{id}")
    public void delete(@PathVariable Long id){
        studentService.delete(id);
    }
}


