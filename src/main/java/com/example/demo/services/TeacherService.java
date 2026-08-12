package com.example.demo.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.TeacherDTO;
import com.example.demo.dto.TeacherNewDTO;
import com.example.demo.dto.TeacherRegisterDTO;
import com.example.demo.entities.Role;
import com.example.demo.entities.Teacher;
import com.example.demo.entities.User;
import com.example.demo.repositories.RoleRepository;
import com.example.demo.repositories.TeacherRepository;
import com.example.demo.repositories.UserRepository;

@Service
public class TeacherService {
	
	@Autowired
    private TeacherRepository teacherRepository;
	
	@Autowired
	private RoleRepository rolerepo;
	
	@Autowired
	private UserRepository userrepo;
	
	@Autowired
	PasswordEncoder encoder;
	
	public List<TeacherNewDTO> getTeachers()
    {
        return teacherRepository.getTeacherList();
    }
	
	public int getTeacherId(int userid) {
		User user = userrepo.findById(userid).get();
		return teacherRepository.getTeacher(user);
	}
	

	 public TeacherRegisterDTO saveTeacher(TeacherRegisterDTO dto) {
		 	
		 	Role role = rolerepo.findById(dto.getRid()).orElseThrow(() ->  new RuntimeException() );
	        User user = new User();

	        user.setUsername(dto.getUsername());
	        user.setPassword(encoder.encode(dto.getPassword()));
	        user.setFname(dto.getFname());
	        user.setLname(dto.getLname());
	        user.setPhone(dto.getPhone());
	        user.setAddress(dto.getAddress());
	        user.setStatus(dto.getStatus());
	        user.setRole(role);

	        Teacher teacher = new Teacher();

	        teacher.setQualification(dto.getQualification());
	        teacher.setDesignation(dto.getDesignation());
	        teacher.setGender(dto.getGender());
	        teacher.setDob(dto.getDob());
	        teacher.setDoj(dto.getDoj());

	        teacher.setUser(user);

	        user.setTeacher(teacher);

	        Teacher saved = teacherRepository.save(teacher);

	        return convertToDTO(saved);

	    }
	 
	 
	 
	 public List<TeacherRegisterDTO> getAllTeachers() {

	        return teacherRepository.findAll()
	                .stream()
	                .map(this::convertToDTO)
	                .collect(Collectors.toList());

	    }
	 
	 private TeacherRegisterDTO convertToDTO(Teacher teacher) {

	        TeacherRegisterDTO dto = new TeacherRegisterDTO();
		 
		 	//TeacherDTO dto = new TeacherDTO();

	        dto.setTid(teacher.getTeacherId());

	        dto.setQualification(teacher.getQualification());
	        dto.setDesignation(teacher.getDesignation());
	        dto.setGender(teacher.getGender());
	        dto.setDob(teacher.getDob());
	        dto.setDoj(teacher.getDoj());

	        User user = teacher.getUser();

	        if (user != null) {

	            dto.setUid(user.getUid());
	            dto.setUsername(user.getUsername());
	            dto.setFname(user.getFname());
	            dto.setLname(user.getLname());
	            dto.setPhone(user.getPhone());
	            dto.setAddress(user.getAddress());
	            dto.setStatus(user.getStatus());
	            dto.setRid(user.getRole().getRid());

	        }

	        return dto;

	    }
	
}
