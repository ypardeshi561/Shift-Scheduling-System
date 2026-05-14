package com.example.Shift_Scheduling_System.repository;

import com.example.Shift_Scheduling_System.entity.Employee;
import com.example.Shift_Scheduling_System.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<Employee> findByUser(User user);
}