package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AssignmentDTO;
import com.example.demo.entities.AssignmentWork;
import com.example.demo.entities.ClassMaster;
import com.example.demo.entities.Subject;
import com.example.demo.entities.Teacher;
import com.example.demo.repositories.AssignmentRepository;
import com.example.demo.repositories.ClassRepository;
import com.example.demo.repositories.SubjectRepository;
import com.example.demo.repositories.TeacherRepository;

@Service
public class AssignmentService {
	
	@Autowired
	private AssignmentRepository assignmentRepository;
	
	@Autowired
	private TeacherRepository teacherRepository;

	@Autowired
	private ClassRepository classRepository;
	
	@Autowired
	private SubjectRepository subjectRepository;
	
	public AssignmentWork saveAssignment(AssignmentDTO dto) {

		AssignmentWork assignment = new AssignmentWork();
		
		Teacher teacher =
		        teacherRepository.findById(dto.getTeacherId())
		        .orElseThrow();
		
		ClassMaster classMaster =
		        classRepository.findById(dto.getClassId())
		        .orElseThrow();
		
		Subject subject =
		        subjectRepository.findById(dto.getSubjectId())
		        .orElseThrow();
		
		assignment.setTeacher(teacher);
		
		assignment.setClassMaster(classMaster);
		
		assignment.setSubject(subject);
		
		assignment.setAssignmentTitle(
		        dto.getAssignmentTitle()
		    );


		    assignment.setRemarks(
		        dto.getRemarks()
		    );


		    assignment.setDate(
		        dto.getDate()
		    );


		    assignment.setDueDate(
		        dto.getDueDate()
		    );


		    assignment.setStatus(
		        dto.getStatus()
		    );
		    
		    return assignmentRepository.save(assignment);
	}
	
	public List<AssignmentWork> getAllAssignments() {

	    return assignmentRepository.findAll();

	}
	
	public AssignmentWork getAssignmentById(Integer id) {


	    return assignmentRepository.findById(id)
	            .orElseThrow();

	}
	
	public void deleteAssignment(Integer id) {

	    assignmentRepository.deleteById(id);

	}
}
