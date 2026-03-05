package com.example.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.student.entity.StudentEntity;
import com.example.student.repository.StudentRepository;

@RestController
public class StudentController {
	@Autowired
	StudentRepository repo;
	@GetMapping("/students")
	public List<StudentEntity> getAllStudents(){
		
	 List<StudentEntity> students=repo.findAll();
		return students;
	}
	
	@GetMapping("student/{id}")
	public StudentEntity getStudents(@PathVariable int id){
		StudentEntity students=repo.findById(id).get();
		return students;
	}
	@PostMapping("/student/add")
	public void createStudent(@RequestBody StudentEntity student) {
		repo.save(student);
	}
	@PutMapping("/update/{id}")
	public StudentEntity updateStudents(@PathVariable int id){
		StudentEntity students=repo.findById(id).get();
		students.setName("kash");
		students.setPercentage(92);
		repo.save(students);
		return students;
	}

	@DeleteMapping("delete/{id}")
	public StudentEntity removeStudents(@PathVariable int id){
		StudentEntity students=repo.findById(id).get();
		repo.delete(students);
		return students;
}
}
