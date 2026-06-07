package com.respapi.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.respapi.demo.entities.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>{
 //select * from stu1 where stuname=e and password=p
	@Query("select u from Student u where email=:e and password=:p")
	public Optional<Student>    checkLogin (String e,String p);

//save => insert new data
//findAll
//findById()
//delete
	//it provides the crud operation methods 
}
