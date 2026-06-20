package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.entities.Employee;
import com.demo.repo.EmpRepo;
@Service
public class EmpService {
	
	@Autowired
	EmpRepo empRepo;
	
	public List<Employee> getAllEmp() {
		return empRepo.findAll();
	}
	
	public void insertEmp(Employee e) {
		empRepo.save(e);
	}
	
	public Employee getEmpById(int id) {
		return empRepo.findById(id).orElse(null);
	}
	
	public void deleteEmp(int id) {
		empRepo.deleteById(id);
	}

	public Employee updateEmp(int id, Employee e) {
		Employee emp = empRepo.findById(id).orElse(null);
		emp.setName(e.getName());
		emp.setSalary(e.getSalary());
		empRepo.save(emp);
		return emp;
	}
}
