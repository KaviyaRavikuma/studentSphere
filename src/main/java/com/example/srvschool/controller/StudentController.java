package com.example.srvschool.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.srvschool.model.Student;
import com.example.srvschool.service.StudentService;

@RestController
public class StudentController {
	
	@Autowired
	private StudentService stuService;
	
	@GetMapping("/api/students")
	public List<Student> apiForAllTeacher()
	{
		return stuService.getAllStudents();
	}
	@GetMapping("/api/students/{id}")
	public Optional<Student> apiForSearchStudent(@PathVariable int id)
	{
		Optional<Student> opt =stuService.searchStudent(id);
		if(opt.isEmpty())
			return Optional.ofNullable(new Student());
		else
			return opt;
	}
	@PostMapping("/api/students")
	public Student apiForAddStudent(@RequestBody Student student)
	{
		Optional<Student> opt= stuService.searchStudent(student.getRoollno());
		if(opt.isEmpty())
			return stuService.addNewStudent(student);
		return new Student();
	}

}
