package com.example.srvschool.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.srvschool.model.Teacher;
import com.example.srvschool.repository.TeacherRepository;

@Service
public class TeacherServiceImpl  implements TeacherService{
	
	@Autowired
	private TeacherRepository teacherRepo;

	@Override
	public List<Teacher> getAllTeacher() {
		// TODO Auto-generated method stub
		return teacherRepo.findAll();
	}

	@Override
	public Optional<Teacher> searchTeacher(int id) {
		// TODO Auto-generated method stub
		return teacherRepo.findById(id);
	}

	@Override
	public Teacher addNewTeacher(Teacher newTeacher) {
		// TODO Auto-generated method stub
		return teacherRepo.save(newTeacher);
	}

	

}
