package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ParentAssignmentDTO;
import com.example.demo.repositories.AssignmentRepository;

@Service
public class ParentAssignmentService {

	 @Autowired
	 private AssignmentRepository repository;
	
	 public List<ParentAssignmentDTO> getAssignments(String username){


	        return repository.findParentAssignments(username);
	 }

}
