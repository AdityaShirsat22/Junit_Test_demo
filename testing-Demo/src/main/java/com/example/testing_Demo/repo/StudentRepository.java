package com.example.testing_Demo.repo;

import com.example.testing_Demo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {

    boolean exitsByEmail(String email);
}
