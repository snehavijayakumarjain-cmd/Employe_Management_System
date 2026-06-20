package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.entities.Employee;
import com.demo.service.EmpService;

@RestController
public class EmpController {
	@Autowired
	EmpService empService;
	
	@GetMapping("/getAllEmp")
	public List<Employee> getAllEmp(){
		return empService.getAllEmp();
	}
	
	@PostMapping("/insertEmp")
	public void insertEmp(@RequestBody Employee e) {
		empService.insertEmp(e);
	}
	
	@GetMapping("/getEmp/{id}")
	public Employee getEmpById(@PathVariable int id) {
		return empService.getEmpById(id);
	}
	
	@PutMapping("/updateEmp/{id}")
	public Employee updateEmp(@PathVariable int id, @RequestBody Employee e) {
		return empService.updateEmp(id, e);
	}
	
	@DeleteMapping("/deleteEmp/{id}")
	public void deleteEmp(@PathVariable int id) {
		empService.deleteEmp(id);
	}
}
