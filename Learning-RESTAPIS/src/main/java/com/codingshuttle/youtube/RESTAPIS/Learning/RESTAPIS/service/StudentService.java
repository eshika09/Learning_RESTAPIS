package com.codingshuttle.youtube.RESTAPIS.Learning.RESTAPIS.service;


import com.codingshuttle.youtube.RESTAPIS.Learning.RESTAPIS.entity.Student;
import com.codingshuttle.youtube.RESTAPIS.Learning.RESTAPIS.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository s1;


    public StudentService(StudentRepository s1) {
        this.s1 = s1;
    }

    public List<Student> getAll(){
        return s1.findAll();
    }
}
