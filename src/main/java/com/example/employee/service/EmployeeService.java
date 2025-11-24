package com.example.employee.service;

import com.example.employee.entity.Employee;

public interface EmployeeService {

        Employee createEmployee(Employee employee);
        Iterable<Employee> getAllEmployees();
        Employee getEmployeeById(Long id);
        Employee updateEmployee(Long id, Employee employee);
        void deleteEmployee(Long id);

}
