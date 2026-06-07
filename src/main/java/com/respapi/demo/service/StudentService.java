package com.respapi.demo.service;

import java.util.List;

import com.respapi.demo.dto.StudentDto;
import com.respapi.demo.dto.StudentLogin;
public interface StudentService {

	public StudentDto insertStudent(StudentDto studentDto);
	public List<StudentDto> getAllStu();
	public StudentDto getStuByRoll(Integer roll)throws Exception;
	public StudentDto updateStudent(StudentDto studentDto)throws Exception;
	public void deleteStuByRoll(Integer roll)throws Exception;
	
	public void login(StudentLogin stuLogin)throws Exception;
}
