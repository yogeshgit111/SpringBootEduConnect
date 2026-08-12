package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.dto.TeacherNewDTO;
import com.example.demo.entities.Teacher;
import com.example.demo.entities.User;

public interface TeacherRepository extends JpaRepository<Teacher, Integer> {

	@Query("""
	        SELECT new com.example.demo.dto.TeacherNewDTO(
	            t.teacherId,
	            CONCAT(t.user.fname,' ',t.user.lname)
	        )
	        FROM Teacher t
	        """)
	    List<TeacherNewDTO> getTeacherList();
	
	@Query("select t.teacherId from Teacher t where user = ?1")
	Integer getTeacher(User uid);
}
