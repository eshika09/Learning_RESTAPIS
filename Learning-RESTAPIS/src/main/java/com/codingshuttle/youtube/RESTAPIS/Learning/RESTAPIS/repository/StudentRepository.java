package com.codingshuttle.youtube.RESTAPIS.Learning.RESTAPIS.repository;

import com.codingshuttle.youtube.RESTAPIS.Learning.RESTAPIS.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
