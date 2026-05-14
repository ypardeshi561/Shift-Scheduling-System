package com.example.Shift_Scheduling_System.repository;

import com.example.Shift_Scheduling_System.entity.Assignment;
import com.example.Shift_Scheduling_System.entity.Employee;
import com.example.Shift_Scheduling_System.entity.Shift;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AssignmentRepository
        extends JpaRepository<Assignment, Long> {

    List<Assignment> findByEmployee(Employee employee);

    boolean existsByEmployeeAndShift(
            Employee employee,
            Shift shift
    );

    List<Assignment> findByShift_Date(LocalDate date);
}