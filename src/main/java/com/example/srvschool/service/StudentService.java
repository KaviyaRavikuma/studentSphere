package com.example.srvschool.service;

import java.util.List;
import java.util.Optional;

import com.example.srvschool.model.Student;

public interface StudentService {
	
	List<Student> getAllStudents();
	
	Optional<Student> searchStudent(int id);
	
	Student addNewStudent(Student newStudent);

}
