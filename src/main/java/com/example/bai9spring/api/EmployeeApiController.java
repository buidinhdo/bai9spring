package com.example.bai9spring.api;

import com.example.bai9spring.model.Employee;
import com.example.bai9spring.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeApiController {

    private final EmployeeService service;

    public EmployeeApiController(EmployeeService service) {
        this.service = service;
    }

    // API 1: Lấy danh sách nhân viên
    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.findAll();
    }

    // API 2: Lấy chi tiết nhân viên theo ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Integer id) {
        return service.findById(id);
    }
}
