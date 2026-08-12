package com.example.demo.controllers;

import java.util.List;

//import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ParentAssignmentDTO;
import com.example.demo.services.ParentAssignmentService;

@RestController
@RequestMapping("/api/parent")
public class ParentDashboardController {

	@Autowired
	private ParentAssignmentService service;
	
	@GetMapping("/assignments")
	public List<ParentAssignmentDTO> getAssignments(Authentication authentication){

	String username = authentication.getName();

	return service.getAssignments(username);

	}
	
}
