package com.studentrest.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentrest.demo.dto.ResponseMsg;
import com.studentrest.demo.dto.StudentDto;
import com.studentrest.demo.dto.StudentLoginDto;
import com.studentrest.demo.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	@Autowired
	StudentService studentService;
	
	@PostMapping("/newstu")
	public ResponseEntity<StudentDto>  insertStu(@RequestBody StudentDto studentDto)
	{ 
		StudentDto sdto= studentService.addStudent(studentDto);
		System.out.println("im from controller : "+sdto);
		return new ResponseEntity<StudentDto>(sdto,HttpStatus.CREATED);
	}
	
	@PutMapping("/updatestu")
	public ResponseEntity<?>  updateStu(@RequestBody StudentDto studentDto) throws Exception
	{ 
		try {
		StudentDto sdto= studentService.editStudent(studentDto);
		return new ResponseEntity<StudentDto>(sdto,HttpStatus.CREATED);
		}
		catch(Exception e)
		{
			return ResponseEntity.badRequest().body(new ResponseMsg(e.getLocalizedMessage()));
		}
	}
	
	
	
	@GetMapping("/allstu")
	public ResponseEntity<List<StudentDto>> viewAllStudents()
	{
	
		List<StudentDto> allStuDto= studentService.listAllStudent();
		
		System.out.println("from the controll "+ allStuDto);
		return new ResponseEntity<List<StudentDto>>(allStuDto,HttpStatus.OK);
	}
	
	@GetMapping("/stu/{r}")
	public ResponseEntity<?> searchByStuRoll(@PathVariable("r")   Integer roll) throws Exception
	{
		try {
	StudentDto stu=	 studentService.getStuByRoll(roll);
	return new ResponseEntity<StudentDto>(stu,HttpStatus.OK);
		}
		catch(Exception e)
		{
			return ResponseEntity.badRequest().body(new ResponseMsg(e.getMessage()));
		}
	
		
	}
	
	
	@DeleteMapping("/delstudent/{roll}")
	public ResponseEntity<?> removeStuByRoll(@PathVariable   Integer roll) throws Exception
	{
		try {
	 	 studentService.deleteStuByRoll(roll);
	return  ResponseEntity.ok(new ResponseMsg("Successfully Deleted"));
		}
		catch(Exception e)
		{
			return ResponseEntity.badRequest().body(new ResponseMsg(e.getMessage()));
		}
	
		
	}
	
	@PostMapping("/signin")
	public ResponseEntity<?> stulogin(@RequestBody StudentLoginDto studentLoginDto) throws Exception {
		{
			try {
					studentService.login(studentLoginDto);
					return  ResponseEntity.ok(new ResponseMsg("Login Successfull"));
			}
			catch(Exception e)
			{
				return ResponseEntity.badRequest().body(new ResponseMsg(e.getMessage()));
			}
		}
			
		}

}
