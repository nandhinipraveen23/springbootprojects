package com.studentrest.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Course {
	
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		Integer courseid;
		String coursename;
		
		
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
