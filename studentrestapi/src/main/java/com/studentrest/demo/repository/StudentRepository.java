package com.studentrest.demo.repository;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.studentrest.demo.entities.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
// select * from student where email = myEmail and password=myPass
	@Query("select s from Student s where email=:myEmail and password=:myPass")
		Optional<Student> checkLogin(String myEmail,String myPass);
	
}
