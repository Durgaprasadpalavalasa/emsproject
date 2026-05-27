package com.prasad.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prasad.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
