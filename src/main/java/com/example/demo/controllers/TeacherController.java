package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.TeacherNewDTO;
import com.example.demo.dto.TeacherRegisterDTO;
import com.example.demo.services.TeacherService;

@RestController
@RequestMapping("/teachers")
public class TeacherController {
	@Autowired
	private TeacherService teacherService;
	
	@PostMapping
    public TeacherRegisterDTO saveTeacher(@RequestBody TeacherRegisterDTO dto) {
        return teacherService.saveTeacher(dto);
    }

//    @GetMapping
//    public List<TeacherRegisterDTO> getAllTeachers() {
//        return teacherService.getAllTeachers();
//    }
    
    @GetMapping
    public List<TeacherNewDTO> getAllNewTeachers()
    {
        return teacherService.getTeachers();
    }
}
