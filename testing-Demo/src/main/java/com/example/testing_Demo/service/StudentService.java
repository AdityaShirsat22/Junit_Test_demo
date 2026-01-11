package com.example.testing_Demo.service;

import com.example.testing_Demo.entity.Student;
import com.example.testing_Demo.repo.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAll(){

        return studentRepository.findAll();

    }

    public Student addStudent(Student student){
        if(studentRepository.exitsByEmail(student.getEmail())){
            throw new IllegalArgumentException("Email Already exist");
        }
        return studentRepository.save(student);
    }

    public void delete(Long id){
        studentRepository.deleteById(id);
    }
}
