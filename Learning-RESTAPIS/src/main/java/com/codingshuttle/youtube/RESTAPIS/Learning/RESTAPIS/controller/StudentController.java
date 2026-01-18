package com.codingshuttle.youtube.RESTAPIS.Learning.RESTAPIS.controller;
import com.codingshuttle.youtube.RESTAPIS.Learning.RESTAPIS.entity.Student;

import com.codingshuttle.youtube.RESTAPIS.Learning.RESTAPIS.dto.StudentDto;
import com.codingshuttle.youtube.RESTAPIS.Learning.RESTAPIS.repository.StudentRepository;
import com.codingshuttle.youtube.RESTAPIS.Learning.RESTAPIS.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/myApi")
public class StudentController {
    @GetMapping("/eshika")
    public StudentDto getStudent(){
        return new StudentDto(41 ,"eshika124", "Eshika");
    }
    @GetMapping("/student/{id}")
    public StudentDto getStudentbyId(){
        return new StudentDto(41 ,"eshika124", "Eshika");
    }
    @GetMapping("/name/{name}")
    public int getNameLength(@PathVariable String name){
    return name.length();
    }
    @GetMapping("/add")
    public int getsum(@RequestParam int x, @RequestParam int y){
        return x+y;
    }
    @GetMapping("/multiply")
    public int getproduct(@RequestParam int x, @RequestParam int y){
        return x*y;
    }
};
