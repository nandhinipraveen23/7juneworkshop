package com.respapi.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.respapi.demo.dto.ResponseErr;
import com.respapi.demo.dto.StudentDto;
import com.respapi.demo.dto.StudentLogin;
import com.respapi.demo.service.StudentService;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "http://127.0.0.1:5500/")
public class StudentController {
	@Autowired
	StudentService studentService;
	
	
	@PostMapping("/newstu")
public ResponseEntity<StudentDto>	 addStu(@RequestBody StudentDto studentDto)
	{
		StudentDto stuDto= studentService.insertStudent(studentDto);
		return new ResponseEntity<StudentDto>(stuDto,HttpStatus.CREATED);
	}

	@GetMapping("/allstu")
	public ResponseEntity<List<StudentDto>> findAllStu()
	{
	 List<StudentDto> allStuDao=	studentService.getAllStu();
	 return  new  ResponseEntity<List<StudentDto>>(allStuDao,HttpStatus.OK);
	}
	
	@GetMapping("/stu/{roll}")
	public ResponseEntity<?> findStudentByRoll(@PathVariable Integer roll)
	{
		try {
		StudentDto sDto=	 studentService.getStuByRoll(roll);
		return new ResponseEntity<StudentDto>(sDto,HttpStatus.OK);
		} catch (Exception e) {
			 
			return ResponseEntity.badRequest().body(new ResponseErr(e.getMessage()));
		}
	}
	
	@PutMapping("/editstu")
public ResponseEntity<?>	 editStuRecord(@RequestBody StudentDto studentDto)
	{
		try {
		
		StudentDto stuDto= studentService.updateStudent(studentDto);
		return new ResponseEntity<StudentDto>(stuDto,HttpStatus.CREATED);
		}
		catch(Exception e)
		{
			return ResponseEntity.badRequest().body(new ResponseErr(e.getMessage()));
		}
		
	}
	@DeleteMapping("/studel/{roll}")
	public ResponseEntity<?> delStuByRollNumber(@PathVariable Integer roll )
	{
		try {
		studentService.deleteStuByRoll(roll);
		return ResponseEntity.ok(new ResponseErr("deleted Successfully"));
		}
		catch(Exception e)
		{
			return ResponseEntity.badRequest().body(new ResponseErr(e.getMessage()));
		}
		
	}

	@PostMapping("/login")
	public ResponseEntity<?> checkMyLogin(@RequestBody StudentLogin stuLogin)
	{
		try{
			studentService.login(stuLogin);
			return ResponseEntity.ok(new ResponseErr("Login Success"));
			}
			catch(Exception e)
			{
			return ResponseEntity.badRequest().body(new ResponseErr(e.getMessage()));

			}
	}
}
