package com.example.demo.dto;

public class AIResponseDTO {

	private String title;
	private String homework;
	
	public AIResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public AIResponseDTO(String title, String homework) {
		super();
		this.title = title;
		this.homework = homework;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getHomework() {
		return homework;
	}

	public void setHomework(String homework) {
		this.homework = homework;
	}
	
	
}
