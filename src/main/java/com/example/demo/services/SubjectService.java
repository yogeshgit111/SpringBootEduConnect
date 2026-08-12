package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repositories.SubjectRepository;
import com.example.demo.dto.*;

@Service
public class SubjectService {
	
	@Autowired
	private SubjectRepository subjectrepository;
	
	public List<SubjectDTO> getSubjects(Integer classId){


		return subjectrepository
		.findByClassMasterClassId(classId)
		.stream()
		.map(s ->
		new SubjectDTO(
		s.getSubjectId(),
		s.getSubjectName()
		))
		.toList();


		}
	
}
