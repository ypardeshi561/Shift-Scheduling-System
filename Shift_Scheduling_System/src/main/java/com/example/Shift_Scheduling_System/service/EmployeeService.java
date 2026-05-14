package com.example.Shift_Scheduling_System.service;

import com.example.Shift_Scheduling_System.dto.CreateEmployeeRequest;
import com.example.Shift_Scheduling_System.entity.Employee;
import com.example.Shift_Scheduling_System.repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepo;

    public Employee createEmployee(
            CreateEmployeeRequest request
    ) {

        if (employeeRepo.existsByEmail(request.getEmail())) {

            throw new RuntimeException(
                    "Employee email already exists"
            );
        }

        Employee employee = Employee.builder()
                .name(request.getName())
                .email(request.getEmail())
                .department(request.getDepartment())
                .build();

        return employeeRepo.save(employee);
    }

    public List<Employee> getAllEmployees() {

        return employeeRepo.findAll();
    }
}