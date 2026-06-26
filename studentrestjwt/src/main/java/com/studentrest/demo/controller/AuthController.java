package com.studentrest.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentrest.demo.dto.ResponseMsg;
import com.studentrest.demo.dto.StudentDto;
import com.studentrest.demo.dto.UserDto;
import com.studentrest.demo.dto.UserLoginDto;
import com.studentrest.demo.entities.Student;
import com.studentrest.demo.repository.StudentRepository;
import com.studentrest.demo.security.JwtUtil;
import com.studentrest.demo.service.StudentService;

@RestController
@RequestMapping("/auth")
public class AuthController {

@Autowired
StudentService studentService;

@Autowired
JwtUtil jwtUtil;

@PostMapping("/signup")
public ResponseEntity<UserDto>  createUser(@RequestBody UserDto userDto)
{ 
	UserDto sdto= studentService.addUser(userDto);
	System.out.println("im from controller : "+sdto);
	return new ResponseEntity<UserDto>(sdto,HttpStatus.CREATED);
}


	@PostMapping("/signin")
	public ResponseEntity<?> userlogin(@RequestBody UserLoginDto userLoginDto) throws Exception {
		{
			try {
				//hari@gma 222
			String token=		studentService.login(userLoginDto); 
			 
				  return  ResponseEntity.ok(new ResponseMsg(token));
			 
			
			}
			catch(Exception e)
			{
				return ResponseEntity.badRequest().body(new ResponseMsg(e.getMessage()));
			}
		}
			
		}
	
}
