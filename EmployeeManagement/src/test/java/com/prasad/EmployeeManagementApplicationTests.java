package com.prasad;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import com.prasad.entity.Employee;
import com.prasad.repository.EmployeeRepository;
import com.prasad.service.EmployeeService;

@SpringBootTest
class EmployeeManagementApplicationTests {


    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    public EmployeeManagementApplicationTests() {

        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllEmployees() {

        List<Employee> employees =
                Arrays.asList(
                        new Employee(
                                1L,
                                "Prasad",
                                "p@gmail.com",
                                30000));

        when(repository.findAll())
                .thenReturn(employees);

        List<Employee> result =
                service.getAllEmployees();

        assertEquals(1, result.size());
    }

    @Test
    void testSaveEmployee() {

        Employee employee =
                new Employee(
                        1L,
                        "Ravi",
                        "r@gmail.com",
                        40000);

        when(repository.save(employee))
                .thenReturn(employee);

        Employee saved =
                service.saveEmployee(employee);

        assertEquals(
                "Ravi",
                saved.getName());
    }

}
