package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AssignmentDTO;
import com.example.demo.entities.AssignmentWork;
import com.example.demo.services.AssignmentService;

@RestController
@RequestMapping("/api/assignments")
@CrossOrigin(origins="http://localhost:5173")
public class AssignmentController {

	@Autowired
	private AssignmentService assignmentService;
	
	@PostMapping
	public ResponseEntity<AssignmentWork> saveAssignment(
	        @RequestBody AssignmentDTO dto) {


	    AssignmentWork saved = assignmentService.saveAssignment(dto);


	    return ResponseEntity.ok(saved);

	}
	
	@GetMapping
	public ResponseEntity<List<AssignmentWork>> getAllAssignments(){


	    return ResponseEntity.ok(
	            assignmentService.getAllAssignments()
	    );

	}
	
	@GetMapping("/{id}")
	public ResponseEntity<AssignmentWork> getById(
	        @PathVariable Integer id){


	    return ResponseEntity.ok(
	            assignmentService.getAssignmentById(id)
	    );

	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(
	        @PathVariable Integer id){


	    assignmentService.deleteAssignment(id);


	    return ResponseEntity.ok(
	            "Assignment deleted successfully"
	    );

	}
	
}
