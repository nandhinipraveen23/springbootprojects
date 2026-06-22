package com.studentrest.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {//student

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer roll;
	String name;
	String email;
	String password;
	public Student(Integer roll, String name, String email, String password) {
		 
		this.roll = roll;
		this.name = name;
		this.email = email;
		this.password = password;
	}
	public Student() {
		super(); 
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
	@Override
	public String toString() {
		return "Student [roll=" + roll + ", name=" + name + ", email=" + email + ", password=" + password + "]";
	}
	
	
	
}
