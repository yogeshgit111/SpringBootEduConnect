package com.example.demo.dto;

public class TeacherNewDTO {

	 private int teacherId;
	    private String teacherName;

	    public TeacherNewDTO(int tid, String teacherName) {
	        this.teacherId = tid;
	        this.teacherName = teacherName;
	    }

//	    public int getTid() {
//	        return tid;
//	    }
	    
	    

	    public String getTeacherName() {
	        return teacherName;
	    }

		public int getTeacherId() {
			return teacherId;
		}

		public void setTeacherId(int teacherId) {
			this.teacherId = teacherId;
		}
}
