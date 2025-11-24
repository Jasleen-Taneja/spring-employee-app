package com.example.employee.service;

import org.springframework.stereotype.Service;

import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeRepository repository) {
            this.repository = repository;
    }

    @Override
    public Employee createEmployee(Employee employee)  {
            return repository.save(employee);
    }
    @Override
    public Iterable<Employee> getAllEmployees() {
            return repository.findAll();
    }       
    @Override
    public Employee getEmployeeById(Long id) {  
            return repository.findById(id).orElse(null);
    }       
    @Override
    public Employee updateEmployee(Long id, Employee employee) {  
            if(repository.existsById(id)) {
                    employee.setId(id);
                    return repository.save(employee);
            }
            return null;
    }   
    @Override
    public void deleteEmployee(Long id) {  
            repository.deleteById(id);
    }   


}
