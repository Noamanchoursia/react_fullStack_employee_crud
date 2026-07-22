package com.example.demo.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

@RestController
public class EmployeeController {
     
	@Autowired
	private EmployeeService empService;
	
	
	@GetMapping("/employees")
	public List<Employee> getAllEmployee(){
		   return empService.getAllEmployee();
	}
	
	@PostMapping("/employees")
	public Employee getAllEmployee(@RequestBody Employee emp){
		System.out.println("post method "+emp);
		   return empService.addEmployee(emp);
		   
	}
	@PutMapping("/employees/{id}")
	public String  updateEmployee(@RequestBody Employee emp , @PathVariable int id){
		   return empService.updateEmployee(emp,id);
		   
	}
	@DeleteMapping("/employees/{id}")
	public String  deleteEmployeeById(@PathVariable  int  id){
		   return empService.deleteEmployeeById(id);
		   
	}
	
}
