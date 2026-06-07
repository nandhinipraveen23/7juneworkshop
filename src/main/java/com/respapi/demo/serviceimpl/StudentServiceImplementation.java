package com.respapi.demo.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.respapi.demo.dto.StudentDto;
import com.respapi.demo.dto.StudentLogin;
import com.respapi.demo.entities.Student;
import com.respapi.demo.repository.StudentRepository;
import com.respapi.demo.service.StudentService;

@Service
public class StudentServiceImplementation implements StudentService {

	@Autowired
	StudentRepository studentRepository;
	
	
	@Override
	public StudentDto insertStudent(StudentDto studentDto) {
// sai,sai@,111
		Student s = new Student();
		s.setName(studentDto.getName());
		s.setEmail(studentDto.getEmail());
		s.setPassword(studentDto.getPassword());
		
Student stuRes=		studentRepository.save(s);
	//	1, sai,sai@,111
		
studentDto.setRoll(stuRes.getRoll());
		return studentDto;
	}


	@Override
	public List<StudentDto> getAllStu() {
		 
		
	List<Student> allStu=	studentRepository.findAll();
	//ankith,sai,sridevi
	
	List<StudentDto> allStuDto= new ArrayList();
	
	for (Student s :allStu ) {
		
		StudentDto sDto = new StudentDto();
		sDto.setRoll(s.getRoll());
		sDto.setName(s.getName());
		sDto.setEmail(s.getEmail());
		sDto.setPassword(s.getPassword());
		allStuDto.add(sDto);
	}
		return allStuDto;
	}


	@Override
	public StudentDto getStuByRoll(Integer roll) throws Exception {


	Student s=	studentRepository.findById(roll).orElseThrow(()->new Exception("Roll no is not found: "+ roll));
		
	StudentDto sDto = new StudentDto();
	sDto.setRoll(s.getRoll());
	sDto.setName(s.getName());
	sDto.setEmail(s.getEmail());
	sDto.setPassword(s.getPassword());
	return sDto;
	}


	@Override
	public StudentDto updateStudent(StudentDto studentDto) throws Exception{
		//3
		Student s=	studentRepository.findById(studentDto.getRoll()).orElseThrow(()->new Exception("Roll no is not found: "+ studentDto.getRoll()));
		/*
		 *  roll = 3
		 * name= sridevi
		 * email= 
		 * pass= 
		 */
		if(studentDto.getName()==null)
		{
			studentDto.setName(s.getName());
		}
		
		if(studentDto.getEmail()==null)
		{
			studentDto.setEmail(s.getEmail());
		}
		if(studentDto.getPassword()==null)
		{
			studentDto.setPassword(s.getPassword());
		}
		
		Student stu = new Student();
		stu.setRoll(studentDto.getRoll());
		stu.setName(studentDto.getName());
		stu.setEmail(studentDto.getEmail());
		stu.setPassword(studentDto.getPassword());
		
		studentRepository.save(stu);
		return studentDto;
	}


	@Override
	public void deleteStuByRoll(Integer roll) throws Exception {
	 
		Student s=	studentRepository.findById(roll).orElseThrow(()->new Exception("Roll no is not found: "+ roll));
		
		studentRepository.delete(s);
		
	}


	@Override
	public void login(StudentLogin stuLogin) throws Exception {

		studentRepository.checkLogin(stuLogin.getEmail(),stuLogin.getPassword()).orElseThrow(()->new Exception("Invalid email or password"));
		
	}

}
