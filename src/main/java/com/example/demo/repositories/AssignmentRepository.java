package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.dto.ParentAssignmentDTO;
import com.example.demo.entities.AssignmentWork;

@Repository
public interface AssignmentRepository 
        extends JpaRepository<AssignmentWork, Integer>{


	@Query("""
			SELECT new com.example.demo.dto.ParentAssignmentDTO(

			    a.assignmentId,

			    CONCAT(st.firstName,' ',st.lastName),

			    c.className,

			    CONCAT(u.fname,' ',u.lname),

			    a.assignmentTitle,

			    a.remarks,

			    a.date,

			    a.dueDate

			)

			FROM AssignmentWork a

			JOIN a.classMaster c

			JOIN a.teacher t

			JOIN t.user u


			JOIN Student st

			ON st.classMaster.classId = c.classId


			JOIN st.parent p

			JOIN p.user pu


			WHERE pu.username = :username

			AND a.status = true

			AND st.studentId = 
			(
			 SELECT MIN(s2.studentId)
			 FROM Student s2
			 JOIN s2.parent p2
			 JOIN p2.user u2
			 WHERE u2.username = :username
			)


			ORDER BY a.dueDate

			""")
			List<ParentAssignmentDTO> findParentAssignments(
			        @Param("username") String username
			);



}
