package com.studentrest.demo.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
 
public class CourseDto {
	
		 
		Integer courseid;
		String coursename;
		
	 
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
		@Override
		public String toString() {
			return "CourseDto [courseid=" + courseid + ", coursename=" + coursename + "]";
		}
		
		
}
