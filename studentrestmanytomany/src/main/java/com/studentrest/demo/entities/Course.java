package com.studentrest.demo.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="coursetbl")
public class Course {
	
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		Integer courseid;
		String coursename;
		
		@ManyToMany(mappedBy = "courses")
		List<Student> students;
		
		
		public List<Student> getStudents() {
			return students;
		}
		public void setStudents(List<Student> students) {
			this.students = students;
		}
		public Course(Integer courseid, String coursename, List<Student> students) {
			super();
			this.courseid = courseid;
			this.coursename = coursename;
			this.students = students;
		}
		public Course() {
			super();
		}
		public Course(Integer courseid, String coursename) {
			super();
			this.courseid = courseid;
			this.coursename = coursename;
		}
		public Integer getCourseid() {
			return courseid;
		}
		public void setCourseid(Integer courseid) {
			this.courseid = courseid;
		}
		public String getCoursename() {
			return coursename;
		}
		public void setCoursename(String coursename) {
			this.coursename = coursename;
		}
		
		
}
