package com.suhasandjava.studentmanagmentsystem;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.suhasandjava.studentmanagmentsystem.entity.Student;
import com.suhasandjava.studentmanagmentsystem.repository.Studentrepository;
import com.suhasandjava.studentmanagmentsystem.service.StudentService;

@Service
public class StudentServiceimpl  implements StudentService{
    
	@Autowired
	Studentrepository studentrepository;
	
	
	@Override
	public List<Student>getAllStudent(){
	
		List<Student> list = studentrepository.findAll();
		return list;
	}
	@Override
	public Student SaveStudent(Student student) {
		return studentrepository.save(student);
	}
	
	@Override
	public Student getbyid(int id) {
		
		return studentrepository.findById(id).get();
		
	}
	
	@Override
	public void  deleteById(int id) {
		
	   studentrepository.deleteById(id);
	  
	}


	
}
