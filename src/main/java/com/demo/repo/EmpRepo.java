package com.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.entities.Employee;

public interface EmpRepo extends JpaRepository<Employee, Integer> {

}
