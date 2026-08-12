package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ClassDTO;
import com.example.demo.dto.SubjectDTO;
import com.example.demo.dto.TeacherNewDTO;
import com.example.demo.services.ClassService;
import com.example.demo.services.SubjectService;
import com.example.demo.services.TeacherService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="http://localhost:5173")
public class SchoolController {

	@Autowired
	private TeacherService teacherService;


	@Autowired
	private ClassService classService;


	@Autowired
	private SubjectService subjectService;
	
	@GetMapping("/teachers")
	public List<TeacherNewDTO> teachers(){

	return teacherService.getTeachers();

	}
	
	@GetMapping("/teachers/{uid}")
	public Integer getteacherid(@PathVariable int  uid){
	   System.out.println("in controller : "+uid);	
	   return teacherService.getTeacherId(uid);

	}
	
	
	@GetMapping("/classes/{teacherId}")
	public List<ClassDTO> classes(
	@PathVariable Integer teacherId){

	return classService.getClasses(teacherId);

	}
	
	@GetMapping("/subjects/{classId}")
	public List<SubjectDTO> subjects(
	@PathVariable Integer classId){

	return subjectService.getSubjects(classId);

	}
	
	
	
}
