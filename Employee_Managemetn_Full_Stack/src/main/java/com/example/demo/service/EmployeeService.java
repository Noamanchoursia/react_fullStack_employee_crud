package com.example.demo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository empRepo;

	public List<Employee> getAllEmployee() {

		return empRepo.findAll();
	}

	public Employee addEmployee(Employee emp) {

		Employee save = empRepo.save(emp);
		System.out.println("in servive layer : check return " + emp);
		return save;
	}

	public String updateEmployee(Employee emp, int id) {

		Employee dbEmp = empRepo.findById(id).orElse(null);
		if (dbEmp != null) {

			emp.setId(dbEmp.getId());
			empRepo.save(emp);
			return "saved succesfull";
		}
		return "Employee not foud";
	}

	public String deleteEmployeeById(int id) {

		Employee byId = empRepo.findById(id).orElse(null);

		if (byId != null) {
			empRepo.delete(byId);
			return "deleted succesfully";
		} else {
			return "Employee not found check the id ";
		}

	}

}
