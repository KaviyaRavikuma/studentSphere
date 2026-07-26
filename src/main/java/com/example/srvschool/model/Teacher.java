package com.example.srvschool.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Entity
public class Teacher {
  
	@Id
	private Integer teacherId;
	
	private String teacherName;
	private String gender;
	private String qualification;
	private String subject;
	
	public Teacher()
	{
		
	}

	public Teacher(Integer teacherId, String teacherName, String gender, String qualification, String subject) {
		
		this.teacherId = teacherId;
		this.teacherName = teacherName;
		this.gender = gender;
		this.qualification = qualification;
		this.subject = subject;
	}

	public Integer getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(Integer teacherId) {
		this.teacherId = teacherId;
	}

	public String getTeacherName() {
		return teacherName;
	}

	public void setTeacherName(String teacherName) {
		this.teacherName = teacherName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getQualification() {
		return qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}
	
	
}
