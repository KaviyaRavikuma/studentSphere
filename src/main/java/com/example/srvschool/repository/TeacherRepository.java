package com.example.srvschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.srvschool.model.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Integer> {

}
