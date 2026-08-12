package com.example.demo.dto;

public class ClassDTO {
	
	private Integer classId;

	private String className;
	
	public ClassDTO(
			Integer classId,
			String className){

			this.classId=classId;
			this.className=className;

		}
	public Integer getClassId(){
		return classId;
		}


		public String getClassName(){
		return className;
		}
}
