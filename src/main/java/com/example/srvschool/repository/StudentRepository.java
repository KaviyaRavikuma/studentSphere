package com.example.srvschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.srvschool.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

}
