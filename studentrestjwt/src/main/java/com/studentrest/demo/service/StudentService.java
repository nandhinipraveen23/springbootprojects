package com.studentrest.demo.service;

import java.util.List;

import com.studentrest.demo.dto.UserDto;
import com.studentrest.demo.dto.UserLoginDto;
import com.studentrest.demo.entities.Student;
import com.studentrest.demo.dto.StudentDto;
import com.studentrest.demo.dto.StudentLoginDto;

public interface StudentService {

	public StudentDto addStudent(StudentDto studentDto);
	public List<StudentDto>   listAllStudent();
	public StudentDto getStuByRoll(Integer roll) throws Exception;
	public StudentDto editStudent(StudentDto studentDto)throws Exception;
	public void deleteStuByRoll(Integer roll) throws Exception;
	
	
	
	
	public UserDto addUser(UserDto userDto);
	public String login(UserLoginDto userLoginDto) throws Exception;
	// email and pass
}
