package com.suhasandjava.studentmanagmentsystem.service;

import java.util.List;

import com.suhasandjava.studentmanagmentsystem.entity.Student;

public interface StudentService {
	public List <Student> getAllStudent();
	public Student SaveStudent(Student student );
	public Student getbyid(int id);
	public void deleteById(int id);
	

}
