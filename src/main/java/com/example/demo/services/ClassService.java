package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ClassDTO;
import com.example.demo.repositories.ClassRepository;


@Service
public class ClassService {
	
	@Autowired
	private ClassRepository classrepository;
	
	public List<ClassDTO> getClasses(Integer teacherId){


		return classrepository
		.findByTeacherTeacherId(teacherId)
		.stream()
		.map(c ->
		new ClassDTO(
		c.getClassId(),
		c.getClassName()
		))
		.toList();


		}
}
