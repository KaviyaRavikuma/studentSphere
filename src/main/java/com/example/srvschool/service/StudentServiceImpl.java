package com.example.srvschool.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.srvschool.model.Student;
import com.example.srvschool.repository.StudentRepository;

@Service
public class StudentServiceImpl  implements StudentService{
	
	@Autowired
	private StudentRepository stuRepo;

	@Override
	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		return stuRepo.findAll();
	}

	@Override
	public Optional<Student> searchStudent(int id) {
		// TODO Auto-generated method stub
		return stuRepo.findById(id);
	}

	@Override
	public Student addNewStudent(Student newStudent) {
		// TODO Auto-generated method stub
		return stuRepo.save(new Student());
	}

	

}
