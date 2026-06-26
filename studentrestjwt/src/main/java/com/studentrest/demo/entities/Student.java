package com.studentrest.demo.entities;

import java.util.List;

import com.studentrest.demo.dto.CourseDto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="studentjwt")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer roll;
	String name;
	String email;
	String password;
	
	 
	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(
	name="student_course",
	 joinColumns = @JoinColumn(name="student_id"),
	 inverseJoinColumns = @JoinColumn(name="coursename")
	)
	List<Course> courses;

	public Student() {
		super();
	}

	public Student(Integer roll, String name, String email, String password, List<Course> courses) {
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

	public List<Course> getCourses() {
		return courses;
	}

	public void setCourses(List<Course> courses) {
		this.courses = courses;
	}

	@Override
	public String toString() {
		return "Student [roll=" + roll + ", name=" + name + ", email=" + email + ", password=" + password + ", courses="
				+ courses + "]";
	} 
	
	
	
	
	
}
