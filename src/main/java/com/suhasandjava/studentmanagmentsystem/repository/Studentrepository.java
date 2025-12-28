package com.suhasandjava.studentmanagmentsystem.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.suhasandjava.studentmanagmentsystem.entity.Student;
  

@Repository
public interface Studentrepository extends JpaRepository<Student,Integer> {
	

	 

}
