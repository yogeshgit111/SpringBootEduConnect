package com.example.demo.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AIDTO;
import com.example.demo.dto.AIResponseDTO;
import com.example.demo.dto.UserRegisterDTO;
import com.example.demo.services.AIService;

import jakarta.annotation.Nullable;

//import io.micrometer.common.lang.Nullable;

@RestController
@RequestMapping("/ai")
@CrossOrigin(origins="http://localhost:5173")
public class AIController {
	
	@Autowired
	AIService aiservice;
	
	private ChatClient chatClient;
	
	public AIController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }
	//public AIResponseDTO answer5(@RequestParam String standard, @RequestParam String subject,@RequestParam String topic)
	
	@PostMapping("/data")
	public AIResponseDTO GenerateData(@RequestBody  AIDTO aidata) {
		
		
		@Nullable AIResponseDTO response= chatClient.prompt()
		.user("""
				You are an expert in school education and curriculum design.

					Create a medium-level assignment based only on the given topic for the specified standard and subject.
					
					Instructions:
					- Use only the information provided below.
					- Do not introduce unrelated topics.
					- If any information cannot be generated, return null for text fields and 0 for numeric fields.
					- Ensure the questions are appropriate for the student's standard, subject and given topic.
					- The assignment should be clear, accurate, and well-structured and based on the given topic.
					
					Input:
					Standard: %s
					Subject: %s
					Topic: %s
				""".formatted(aidata.getClassName(), aidata.getSubjectName(), aidata.getTopic()))
		.call()
		//.entity(LanguageList.class);
		.entity(AIResponseDTO.class);
		//.formatted(standard, subject, topic))
		//return Map.of("response",response);
		return response;
	}
	
//	@PostMapping("/data")
//	public AIResponseDTO GenerateData(@RequestBody  AIDTO aidata) {		
//		return ;
//	}
//	
}
