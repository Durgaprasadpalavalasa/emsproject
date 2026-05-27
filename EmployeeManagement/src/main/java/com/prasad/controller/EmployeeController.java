package com.prasad.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prasad.dto.EmployeeDTO;
import com.prasad.entity.Employee;
import com.prasad.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // CREATE
    @PostMapping("/reg")
    public ResponseEntity<Employee> createEmployee(
            @Valid @RequestBody EmployeeDTO dto) {

        Employee employee = new Employee();

        employee.setName(dto.getName());

        employee.setEmail(dto.getEmail());

        employee.setSalary(dto.getSalary());

        Employee saved =
                service.saveEmployee(employee);

        return new ResponseEntity<>(
                saved,
                HttpStatus.CREATED);
    }

    // GET ALL
    @GetMapping("/all")
    public List<Employee> getAllEmployees() {

        return service.getAllEmployees();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(
            @PathVariable Long id) {

        Employee employee =
                service.getEmployeeById(id);

        if (employee != null) {

            return new ResponseEntity<>(
                    employee,
                    HttpStatus.OK);
        }

        return new ResponseEntity<>(
                HttpStatus.NOT_FOUND);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDTO dto) {

        Employee employee = new Employee();

        employee.setName(dto.getName());

        employee.setEmail(dto.getEmail());

        employee.setSalary(dto.getSalary());

        Employee updatedEmployee =
                service.updateEmployee(
                        id,
                        employee);

        if (updatedEmployee != null) {

            return new ResponseEntity<>(
                    updatedEmployee,
                    HttpStatus.OK);
        }

        return new ResponseEntity<>(
                HttpStatus.NOT_FOUND);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable Long id) {

        String message =
                service.deleteEmployee(id);

        return new ResponseEntity<>(
                message,
                HttpStatus.OK);
    }
}