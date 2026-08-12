package com.example.demo.dto;

import java.time.LocalDate;

public class ParentAssignmentDTO {

	private Integer assignmentId;
	
	private String studentName;
	
	private String className;
	
	private String teacherName;
	
	private String assignmentTitle;

	private String remarks;

	private LocalDate date;

	private LocalDate dueDate;

	public ParentAssignmentDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ParentAssignmentDTO(Integer assignmentId, String studentName, String className, String teacherName,
			String assignmentTitle, String remarks, LocalDate date, LocalDate dueDate) {
		super();
		this.assignmentId = assignmentId;
		this.studentName = studentName;
		this.className = className;
		this.teacherName = teacherName;
		this.assignmentTitle = assignmentTitle;
		this.remarks = remarks;
		this.date = date;
		this.dueDate = dueDate;
	}

	public Integer getAssignmentId() {
		return assignmentId;
	}

	public void setAssignmentId(Integer assignmentId) {
		this.assignmentId = assignmentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getClassName() {
		return className;
	}

	public void setClassName(String className) {
		this.className = className;
	}

	public String getTeacherName() {
		return teacherName;
	}

	public void setTeacherName(String teacherName) {
		this.teacherName = teacherName;
	}

	public String getAssignmentTitle() {
		return assignmentTitle;
	}

	public void setAssignmentTitle(String assignmentTitle) {
		this.assignmentTitle = assignmentTitle;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}
	
	
	
}
