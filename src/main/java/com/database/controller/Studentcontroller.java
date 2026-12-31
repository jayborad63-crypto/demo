	
	package com.database.controller;
	
	import java.util.List;
	
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.RestController;
	import org.springframework.web.bind.annotation.RequestMapping;
	import org.springframework.web.bind.annotation.PostMapping;
	import org.springframework.web.bind.annotation.GetMapping;
	import org.springframework.web.bind.annotation.RequestBody;
	
	import com.database.entity.Student;
	import com.database.service.StudentService;
	
	@RestController
	@RequestMapping("/students")
	public class Studentcontroller {
	
	    @Autowired
	    StudentService service;
	
	    @PostMapping("/msg")
	    public Student save(@RequestBody Student student) {
	        return service.saveStudent(student);
	    }
	
	    @GetMapping
	    public List<Student> getAll() {
	        return service.getStudent();
	    }
	}
	
	
