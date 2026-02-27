package com.example.service;

import com.example.model.Employee;
import com.example.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class EmployeeService {

    private EmployeeRepository repository;

    @Autowired
    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public void addEmployee(Employee employee) {
        repository.addEmployee(employee);
    }

    public List<Employee> getEmployees() {
        return repository.getAllEmployees();
    }

    public void deleteEmployee(int id) {
        repository.deleteEmployee(id);
    }
}