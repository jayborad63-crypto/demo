
package com.database.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.database.entity.Student;
import com.database.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    StudentRepository repository;

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    public List<Student> getStudent() {
        return repository.findAll();
    }
}
