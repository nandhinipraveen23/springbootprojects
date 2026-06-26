package com.studentrest.demo.serviceimplementation;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentrest.demo.dto.CourseDto;
import com.studentrest.demo.dto.StudentDto;
import com.studentrest.demo.dto.UserDto;
import com.studentrest.demo.dto.UserLoginDto;
import com.studentrest.demo.dto.StudentLoginDto;
import com.studentrest.demo.entities.Course;
import com.studentrest.demo.entities.Student;
import com.studentrest.demo.repository.CourseRepository;
import com.studentrest.demo.repository.StudentRepository;
import com.studentrest.demo.security.JwtUtil;
import com.studentrest.demo.service.StudentService;

@Service
public class StudentServiceImplementation implements StudentService {
	@Autowired
	StudentRepository studentRepository;
	@Autowired
	CourseRepository courseRepository;
	
	@Autowired
	JwtUtil jwtUtil;
	
	public UserDto addUser(UserDto userDto) {

		Student s = new Student(); 
		s.setName(userDto.getName());
		s.setEmail(userDto.getEmail());
		s.setPassword(userDto.getPassword());
		
		 
		
	Student res=studentRepository.save(s);// 1,nandhini,nan@gmail.com,123
	// studentDto.
	userDto.setRoll(res.getRoll());
	 
	return userDto;
	}
	
	
	
	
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
			 
			if(existingcourse!=null)
			{
				courseList.add(existingcourse);
			}
			
			
			else {
			
			Course newCourse = new Course();
			//newCourse.setCourseid(courseDt.getCourseid());
			newCourse.setCoursename(courseDt.getCoursename());
			courseList.add(newCourse);
		}
			}
		 
		s.setCourses(courseList);
		
	Student res=studentRepository.save(s);// 1,nandhini,nan@gmail.com,123
	// studentDto.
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
	
	//1,rasheed,rasheedgmai.,222 java,python
		if(studentDto.getName()!=null) 
		{
			oldStu.setName(studentDto.getName()); // newname
			
		}
		 //rasheedmd
		if(studentDto.getEmail()!=null)
		{
			oldStu.setEmail(studentDto.getEmail());// email
			
		}  //rasheedmd@gma
		if(studentDto.getPassword()!=null)
		{
			oldStu.setPassword(studentDto.getPassword());
			
		}//111
		 
		 
		if(studentDto.getCourses()!=null && !studentDto.getCourses().isEmpty())
		{
			
			
			 List<Course> updateCourseList = new ArrayList<>();
			 
			 for (CourseDto courseDto  : studentDto.getCourses())
			 {
				 
	Course course = courseRepository.getBycoursename(courseDto.getCoursename())
	.orElseGet(()->{
					Course newCourse = new Course();
					newCourse.setCourseid(courseDto.getCourseid());
					newCourse.setCoursename(courseDto.getCoursename());
					return newCourse;
					
			 });
				updateCourseList.add(course) ;
			 }
			 
			 oldStu.setCourses(updateCourseList);
		}
		

		 
	Student stu= studentRepository.save(oldStu); 
	 
	StudentDto sdto = new StudentDto();
		sdto.setRoll(stu.getRoll());
		sdto.setName(stu.getName());
		sdto.setEmail(stu.getEmail());
		sdto.setPassword(stu.getPassword());
		
		List<CourseDto> cdto = new ArrayList<>();
		for(Course c : stu.getCourses())
		{
			CourseDto courseDt = new CourseDto();
			courseDt.setCourseid(c.getCourseid());
			courseDt.setCoursename(c.getCoursename());
			cdto.add(courseDt);
		}
		sdto.setCourses(cdto);
		
		return sdto;
	}

	@Override
	public void deleteStuByRoll(Integer roll) throws Exception {
		Student oldStu= studentRepository.findById(roll)
				.orElseThrow(()-> new Exception("Stu not found to delete"));
		studentRepository.delete(oldStu);
	}

	@Override
	public String login(UserLoginDto userLoginDto) throws Exception {

	 Student user=	studentRepository.checkLogin(userLoginDto.getEmail(), userLoginDto.getPassword())
			.orElseThrow(()->new Exception("Invalid email or password"));
	 
	 
	 String token = jwtUtil.generateToken(user.getEmail());
	 
		return token;
	}

}
