package com.example.employee.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.employee.service.EmployeeService;
import com.example.employee.entity.Employee; 

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

  @GetMapping
    public Iterable<com.example.employee.entity.Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }
    
    @PostMapping    
    public Employee createEmployee(@RequestBody com.example.employee.entity.Employee employee) {
        return employeeService.createEmployee(employee);
    }
    

}
   
    
