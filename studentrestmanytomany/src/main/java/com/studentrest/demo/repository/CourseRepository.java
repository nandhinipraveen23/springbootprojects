package com.studentrest.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentrest.demo.entities.Course;

public interface CourseRepository  extends JpaRepository<Course, Integer>{

	Optional<Course> getBycoursename(String coursename);
}
