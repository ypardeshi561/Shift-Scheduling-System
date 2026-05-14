package com.example.Shift_Scheduling_System.controller;

import com.example.Shift_Scheduling_System.entity.Assignment;
import com.example.Shift_Scheduling_System.entity.Employee;
import com.example.Shift_Scheduling_System.entity.User;

import com.example.Shift_Scheduling_System.repository.EmployeeRepository;

import com.example.Shift_Scheduling_System.service.AssignmentService;
import com.example.Shift_Scheduling_System.service.EmployeeService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.Authentication;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private AssignmentService assignmentService;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private EmployeeRepository employeeRepository;

    /*
     * GET LOGGED-IN EMPLOYEE PROFILE
     */
    @GetMapping("/me")
    public Employee getMyProfile(
            Authentication authentication
    ) {

        User user =
                (User) authentication.getPrincipal();

        return employeeRepository
                .findByUser(user)
                .orElseThrow();
    }

    /*
     * GET LOGGED-IN EMPLOYEE SCHEDULE
     */
    @GetMapping("/my-schedule")
    public List<Assignment> getMySchedule(
            Authentication authentication
    ) {

        User user =
                (User) authentication.getPrincipal();

        Employee employee =
                employeeRepository
                        .findByUser(user)
                        .orElseThrow();

        return assignmentService
                .getEmployeeSchedule(employee.getId());
    }

    /*
     * ADMIN PURPOSE
     * GET ALL EMPLOYEES
     */
//    @GetMapping("/all")
//    public List<Employee> getAllEmployees() {
//
//        return employeeService.getAllEmployees();
//    }
}