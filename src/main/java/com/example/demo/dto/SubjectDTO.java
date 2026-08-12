package com.example.demo.dto;

public class SubjectDTO {
	private Integer subjectId;

	private String subjectName;

	public SubjectDTO(
			Integer subjectId,
			String subjectName){

			this.subjectId=subjectId;
			this.subjectName=subjectName;

	}
	
	public Integer getSubjectId(){
		return subjectId;
	}


	public String getSubjectName(){
		return subjectName;
	}
}
