package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.ClassMaster;

@Repository
public interface ClassRepository extends JpaRepository<ClassMaster, Integer>{

	List<ClassMaster> findByTeacherTeacherId(Integer teacherId);
}
