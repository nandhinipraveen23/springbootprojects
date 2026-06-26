package com.studentrest.demo.dto;

import java.util.List;

import com.studentrest.demo.dto.CourseDto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

 
public class StudentDto {

 
	Integer roll;
	String name;
	String email;
	String password;
	
 
	List<CourseDto> courses;

	public StudentDto() {
		super();
	}

	@Override
	public String toString() {
		return "StudentDto [roll=" + roll + ", name=" + name + ", email=" + email + ", password=" + password
				+ ", courses=" + courses + "]";
	}

	public StudentDto(Integer roll, String name, String email, String password, List<CourseDto> courses) {
		super();
		this.roll = roll;
		this.name = name;
		this.email = email;
		this.password = password;
		this.courses = courses;
	}

	public Integer getRoll() {
		return roll;
	}

	public void setRoll(Integer roll) {
		this.roll = roll;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public List<CourseDto> getCourses() {
		return courses;
	}

	public void setCourses(List<CourseDto> courses) {
		this.courses = courses;
	} 
	
	
	
	
	
}
