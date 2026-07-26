package com.example.srvschool.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Student {
	
	@Id
	private Integer roollno;
	private String name;
	private String gender;
	private Integer std;
	private Character section;
	
	@ManyToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name ="teacher_id",referencedColumnName = "teacherId")
	private Teacher inChargePerson;
	
	public Student(){}

	public Student(Integer roollno, String name, String gender, Integer std, Character section,
			Teacher inChargePerson) {
		
		this.roollno = roollno;
		this.name = name;
		this.gender = gender;
		this.std = std;
		this.section = section;
		this.inChargePerson = inChargePerson;
	}

	public Integer getRoollno() {
		return roollno;
	}

	public void setRoollno(Integer roollno) {
		this.roollno = roollno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Integer getStd() {
		return std;
	}

	public void setStd(Integer std) {
		this.std = std;
	}

	public Character getSection() {
		return section;
	}

	public void setSection(Character section) {
		this.section = section;
	}

	public Teacher getInChargePerson() {
		return inChargePerson;
	}

	public void setInChargePerson(Teacher inChargePerson) {
		this.inChargePerson = inChargePerson;
	}
	
	

}
