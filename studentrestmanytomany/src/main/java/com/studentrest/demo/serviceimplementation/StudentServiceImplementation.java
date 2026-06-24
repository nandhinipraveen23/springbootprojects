package com.studentrest.demo.serviceimplementation;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentrest.demo.dto.CourseDto;
import com.studentrest.demo.dto.StudentDto;
import com.studentrest.demo.dto.StudentLoginDto;
import com.studentrest.demo.entities.Course;
import com.studentrest.demo.entities.Student;
import com.studentrest.demo.repository.CourseRepository;
import com.studentrest.demo.repository.StudentRepository;
import com.studentrest.demo.service.StudentService;

@Service
public class StudentServiceImplementation implements StudentService {
	@Autowired
	StudentRepository studentRepository;
	@Autowired
	CourseRepository courseRepository;
	@Override
	public StudentDto addStudent(StudentDto studentDto) {

		Student s = new Student(); 
		s.setName(studentDto.getName());
		s.setEmail(studentDto.getEmail());
		s.setPassword(studentDto.getPassword());
		
		List<Course> courseList  = new ArrayList();
		//dnt have anydata in the table
		for (CourseDto courseDt  : studentDto.getCourses() )  
		{
			Course  existingcourse= courseRepository.getBycoursename(courseDt.getCoursename()) 
					.orElse(null);
			// id1  , namejava
			if(existingcourse!=null)
			{
				courseList.add(existingcourse);
			}
			
			
			
			//1 , java
			
			
			else {
			
			Course newCourse = new Course();
			//newCourse.setCourseid(courseDt.getCourseid());
			newCourse.setCoursename(courseDt.getCoursename());
			courseList.add(newCourse);
		}}
		 
		s.setCourses(courseList);
		
	Student res=studentRepository.save(s);// 1,nandhini,nan@gmail.com,123
	studentDto.setRoll(res.getRoll());
	 
	return studentDto;
	}

	@Override
	public List<StudentDto> listAllStudent() {


	List<Student> allStudents=	studentRepository.findAll();
	System.out.println("allstu ent: "+ allStudents);
	//1 gupta 2 empty 3 harika entities
	
	List<StudentDto> allStudentDto= new ArrayList<>();
	for (Student stu : allStudents)
	{
		StudentDto sdto = new StudentDto();
		sdto.setRoll(stu.getRoll());
		sdto.setName(stu.getName());
		sdto.setEmail(stu.getEmail());
		sdto.setPassword(stu.getPassword());
		 
	List<CourseDto> courseDtoList  = new ArrayList();
		
		for (Course  course  : stu.getCourses() )  
		{// java , py
			CourseDto c = new CourseDto();
			c.setCourseid(course.getCourseid());
			c.setCoursename(course.getCoursename());
			courseDtoList.add(c);
		}
		 
		sdto.setCourses(courseDtoList);
		allStudentDto.add(sdto);
	 
	
	}
	
	System.out.println("allStudentDto: "+allStudentDto);
		return allStudentDto;
	}

	@Override
	public StudentDto getStuByRoll(Integer roll)throws Exception {
		 
	Student stu=studentRepository.findById(roll).orElseThrow(()->new Exception("Roll  not found "+roll));
	
	StudentDto sdto = new StudentDto();
	sdto.setRoll(stu.getRoll());
	sdto.setName(stu.getName());
	sdto.setEmail(stu.getEmail());
	sdto.setPassword(stu.getPassword());
	
	
	
	List<CourseDto> courseDtoList  = new ArrayList();
	
	for (Course  course  : stu.getCourses() )  
	{// java , py
		CourseDto c = new CourseDto();
		c.setCourseid(course.getCourseid());
		c.setCoursename(course.getCoursename());
		courseDtoList.add(c);
	}
	
	 
	sdto.setCourses(courseDtoList);
	
	
	 
		return sdto;
	}

	@Override
	public StudentDto editStudent(StudentDto studentDto)throws Exception {
		Student oldStu= studentRepository.findById(studentDto.getRoll())
				.orElseThrow(()-> new Exception("Stu not found"));
		// 3, name,email,pass 
		//only the email 
		/*
		 *  "roll": 3,
        "name": "harika",
        "email": "harik@gmail.com",
        "password": "1111" => 4444
		 */
	
		if(studentDto.getName()!=null) 
		{
			oldStu.setName(studentDto.getName()); // newname
			
		}
		 
		if(studentDto.getEmail()!=null)
		{
			oldStu.setEmail(studentDto.getEmail());// email
			
		}
		 //4444
		if(studentDto.getPassword()!=null)
		{
			oldStu.setPassword(studentDto.getPassword());
			
		}
		 
		 
	 
		 
	Student stu= studentRepository.save(oldStu); 
	 
	 StudentDto sdto = new StudentDto();
		sdto.setRoll(stu.getRoll());
		sdto.setName(stu.getName());
		sdto.setEmail(stu.getEmail());
		sdto.setPassword(stu.getPassword());
		return sdto;
	}

	@Override
	public void deleteStuByRoll(Integer roll) throws Exception {
		Student oldStu= studentRepository.findById(roll)
				.orElseThrow(()-> new Exception("Stu not found to delete"));
		studentRepository.delete(oldStu);
	}

	@Override
	public void login(StudentLoginDto studentLoginDto) throws Exception {

	 	studentRepository.checkLogin(studentLoginDto.getEmail(), studentLoginDto.getPassword())
			.orElseThrow(()->new Exception("Invalid email or password"));
		
	}

}
