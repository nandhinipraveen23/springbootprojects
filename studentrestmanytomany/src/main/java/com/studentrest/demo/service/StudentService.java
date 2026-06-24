package com.studentrest.demo.service;

import java.util.List;

import com.studentrest.demo.dto.StudentDto;
import com.studentrest.demo.dto.StudentLoginDto;

public interface StudentService {

	public StudentDto addStudent(StudentDto studentDto);
	public List<StudentDto>   listAllStudent();
	public StudentDto getStuByRoll(Integer roll) throws Exception;
	public StudentDto editStudent(StudentDto studentDto)throws Exception;
	public void deleteStuByRoll(Integer roll) throws Exception;
	
	public void login(StudentLoginDto studentLoginDto) throws Exception;
	// email and pass
}
