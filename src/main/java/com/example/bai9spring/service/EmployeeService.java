package com.example.bai9spring.service;

import com.example.bai9spring.model.Employee;
import com.example.bai9spring.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> findAll() {
        return repository.findAll();
    }

    public Employee findById(Integer id) {
        return repository.findById(id).orElse(null);
    }
}
