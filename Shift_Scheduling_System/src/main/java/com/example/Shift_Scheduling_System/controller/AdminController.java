
package com.example.Shift_Scheduling_System.controller;

import com.example.Shift_Scheduling_System.dto.CreateEmployeeRequest;
import com.example.Shift_Scheduling_System.dto.CreateShiftRequest;

import com.example.Shift_Scheduling_System.entity.Assignment;
import com.example.Shift_Scheduling_System.entity.Employee;
import com.example.Shift_Scheduling_System.entity.Shift;

import com.example.Shift_Scheduling_System.service.AssignmentService;
import com.example.Shift_Scheduling_System.service.EmployeeService;
import com.example.Shift_Scheduling_System.service.ShiftService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private ShiftService shiftService;

    @Autowired
    private AssignmentService assignmentService;

    
    // EMPLOYEE CRUD

    @PostMapping("/Createemployees")
    public ResponseEntity<Employee> createEmployee(

            @Valid
            @RequestBody
            CreateEmployeeRequest request
    ) {

        Employee employee =
                employeeService.createEmployee(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(employee);
    }

    @GetMapping("/Getemployees")
    public ResponseEntity<List<Employee>> getAllEmployees() {

        return ResponseEntity.ok(
                employeeService.getAllEmployees()
        );
    }

    
    // SHIFT CRUD

    @PostMapping("/Createshifts")
    public ResponseEntity<Shift> createShift(

            @Valid
            @RequestBody
            CreateShiftRequest request
    ) {

        Shift shift =
                shiftService.createShift(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(shift);
    }

    @GetMapping("/Getshifts")
    public ResponseEntity<List<Shift>> getAllShifts() {

        return ResponseEntity.ok(
                shiftService.getAllShifts()
        );
    }

   
    
    // ASSIGN SHIFT

    @PostMapping("/assign/{empId}/{shiftId}")
    public ResponseEntity<Assignment> assignShift(

            @PathVariable Long empId,

            @PathVariable Long shiftId
    ) {

        Assignment assignment =
                assignmentService.assignShift(
                        empId,
                        shiftId
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(assignment);
    }
    
    
}

