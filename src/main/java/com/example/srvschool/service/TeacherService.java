package com.example.srvschool.service;

import java.util.List;
import java.util.Optional;

import com.example.srvschool.model.Teacher;

public interface TeacherService {
	
	List<Teacher> getAllTeacher();
	
	Optional<Teacher> searchTeacher(int id);
	
	Teacher addNewTeacher(Teacher newTeacher);

}
