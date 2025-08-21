package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private  EmployeeService service;

    

    @GetMapping
    public List<Employee> getAllEmployees(HttpServletRequest request) {
        if (request.getLocalPort() == 2002) {
            return service.getAllEmployees();
        }
        throw new RuntimeException("This endpoint is not available on port " + request.getLocalPort());
    }

    @GetMapping("/{id}")
    public Optional<Employee> getEmployeeById(@PathVariable Long id, HttpServletRequest request) {
        if (request.getLocalPort() == 4002) {
            return service.getEmployeeById(id);
        }
        throw new RuntimeException("This endpoint is not available on port " + request.getLocalPort());
    }
}
