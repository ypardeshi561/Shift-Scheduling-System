package com.example.Shift_Scheduling_System.service;

import com.example.Shift_Scheduling_System.entity.Assignment;
import com.example.Shift_Scheduling_System.entity.Employee;
import com.example.Shift_Scheduling_System.entity.Shift;

import com.example.Shift_Scheduling_System.repository.AssignmentRepository;
import com.example.Shift_Scheduling_System.repository.EmployeeRepository;
import com.example.Shift_Scheduling_System.repository.ShiftRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssignmentService {

    @Autowired
    private AssignmentRepository assignmentRepo;

    @Autowired
    private EmployeeRepository employeeRepo;

    @Autowired
    private ShiftRepository shiftRepo;

    public Assignment assignShift(
            Long empId,
            Long shiftId
    ) {

        Employee employee = employeeRepo
                .findById(empId)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));

        Shift shift = shiftRepo
                .findById(shiftId)
                .orElseThrow(() ->
                        new RuntimeException("Shift not found"));

        if (assignmentRepo.existsByEmployeeAndShift(
                employee,
                shift
        )) {

            throw new RuntimeException(
                    "Employee already assigned to this shift"
            );
        }

        if (isConflict(employee, shift)) {

            throw new RuntimeException(
                    "Shift conflict detected"
            );
        }

        Assignment assignment = Assignment.builder()
                .employee(employee)
                .shift(shift)
                .build();

        return assignmentRepo.save(assignment);
    }

    public boolean isConflict(
            Employee employee,
            Shift newShift
    ) {

        List<Assignment> assignments =
                assignmentRepo.findByEmployee(employee);

        for (Assignment assignment : assignments) {

            Shift existing = assignment.getShift();

            if (existing.getDate()
                    .equals(newShift.getDate())) {

                boolean overlap =
                        !(newShift.getEndTime()
                                .isBefore(existing.getStartTime())
                                ||
                                newShift.getStartTime()
                                        .isAfter(existing.getEndTime()));

                if (overlap) {

                    return true;
                }
            }
        }

        return false;
    }

    public List<Assignment> getEmployeeSchedule(
            Long empId
    ) {

        Employee employee = employeeRepo
                .findById(empId)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));

        return assignmentRepo.findByEmployee(employee);
    }
}