package com.suhasandjava.studentmanagmentsystem.controller;

import java.lang.ProcessBuilder.Redirect;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.suhasandjava.studentmanagmentsystem.entity.Student;
import com.suhasandjava.studentmanagmentsystem.service.StudentService;
import org.springframework.web.bind.annotation.RequestParam;




@org.springframework.stereotype.Controller
public class Controller {
	@Autowired
	private StudentService service ;
	
	
	@GetMapping("/students")
	public String getAllStudent(Model model) {
		System.out.print(service.getAllStudent());
		
		model.addAttribute("students",service.getAllStudent());	
		return "Student";
		
	}
	@GetMapping("/students/add") 
	public String createStudentForm(Model model) {
	    model.addAttribute("student", new Student());
	    return "Createform";
	}

	 
	 @PostMapping("/students/save")
	 public String SaveStudent(@ModelAttribute("students")Student student) {
		 service.SaveStudent(student);
		 return"redirect:/students";
	 }
	 
	  @GetMapping("/students/edit/{id}")
	 public String editStudentForm(@PathVariable int id,Model model) {
		 
		model.addAttribute("student",service.getbyid(id));
		
		return "update_student";
	 }
	  
	  @GetMapping("/students/delete/{id}")
	  public String deleteStudent(@PathVariable int id) {
	      service.deleteById(id);
	      return "redirect:/students";
	  }

}
