package com.prasad.service;


import java.util.List;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prasad.entity.Employee;
import com.prasad.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    EmployeeService.class);

    @Autowired
    private EmployeeRepository repository;

    // CREATE
    public Employee saveEmployee(
            Employee employee) {

        logger.info(
                "Saving employee: {}",
                employee.getName());

        return repository.save(employee);
    }

    // GET ALL
    public List<Employee> getAllEmployees() {

        logger.info(
                "Fetching all employees");

        return repository.findAll();
    }

    // GET BY ID
    public Employee getEmployeeById(Long id) {

        logger.info(
                "Fetching employee by id: {}",
                id);

        return repository.findById(id)
                .orElse(null);
    }

    // UPDATE
    public Employee updateEmployee(
            Long id,
            Employee newEmployee) {

        Employee employee =
                repository.findById(id)
                        .orElse(null);

        if (employee != null) {

            employee.setName(
                    newEmployee.getName());

            employee.setEmail(
                    newEmployee.getEmail());

            employee.setSalary(
                    newEmployee.getSalary());

            logger.info(
                    "Updating employee id: {}",
                    id);

            return repository.save(employee);
        }

        return null;
    }

    // DELETE
    public String deleteEmployee(Long id) {

        repository.deleteById(id);

        logger.info(
                "Deleted employee id: {}",
                id);

        return "Employee Deleted Successfully";
    }
}