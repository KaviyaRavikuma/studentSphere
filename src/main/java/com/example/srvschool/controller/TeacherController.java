package com.example.srvschool.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.srvschool.model.Teacher;
import com.example.srvschool.service.TeacherService;

@RestController
public class TeacherController {
	@Autowired
	private TeacherService teacherService;
	
	@GetMapping("/api/teachers")
	public List<Teacher> apiForAllTeaher()
	{
		return teacherService.getAllTeacher();
	}
	@GetMapping("api/teachers/{id}")
	public Optional<Teacher> apiForSearchTeacher(@PathVariable int id)
	{
		Optional<Teacher> opt =teacherService.searchTeacher(id);
		if(opt.isEmpty())
			
		return Optional.ofNullable(new Teacher());
		else
			return opt;

}
	@PostMapping("api/teachers")
	public Teacher apiForAddTeacher(@RequestBody Teacher teacher)
	{
		Optional<Teacher> opt = teacherService.searchTeacher(teacher.getTeacherId());
		if(opt.isEmpty())
			return teacherService.addNewTeacher(teacher);
		return new Teacher();
	} 
}
