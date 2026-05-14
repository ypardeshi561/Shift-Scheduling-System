package com.example.Shift_Scheduling_System.controller;

import com.example.Shift_Scheduling_System.dto.AuthResponse;
import com.example.Shift_Scheduling_System.dto.LoginRequest;
import com.example.Shift_Scheduling_System.dto.RegisterEmployeeRequest;

import com.example.Shift_Scheduling_System.entity.Employee;
import com.example.Shift_Scheduling_System.entity.Role;
import com.example.Shift_Scheduling_System.entity.User;

import com.example.Shift_Scheduling_System.repository.EmployeeRepository;
import com.example.Shift_Scheduling_System.repository.UserRepository;

import com.example.Shift_Scheduling_System.security.JwtUtil;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /*
     * LOGIN
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(

            @RequestBody LoginRequest request
    ) {

        User user =
                userRepository
                        .findByUsername(request.getUsername())
                        .orElse(null);

        if (user == null) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("User not found");
        }

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        )) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid password");
        }

        String token =
                jwtUtil.generateToken(
                        user.getUsername()
                );

        AuthResponse response =
                AuthResponse.builder()
                        .token(token)
                        .username(user.getUsername())
                        .role(user.getRole().name())
                        .build();

        return ResponseEntity.ok(response);
    }

    /*
     * REGISTER EMPLOYEE
     */
    @PostMapping("/register-employee")
    public ResponseEntity<?> registerEmployee(

            @Valid
            @RequestBody
            RegisterEmployeeRequest request
    ) {

        /*
         * Duplicate username check
         */
        if (userRepository.existsByUsername(
                request.getUsername()
        )) {

            return ResponseEntity
                    .badRequest()
                    .body("Username already exists");
        }

        /*
         * Duplicate email check
         */
        if (employeeRepository.existsByEmail(
                request.getEmail()
        )) {

            return ResponseEntity
                    .badRequest()
                    .body("Email already exists");
        }

        /*
         * CREATE USER
         */
        User user = User.builder()
                .username(request.getUsername())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )
                .role(Role.EMPLOYEE)
                .build();

        userRepository.save(user);

        /*
         * CREATE EMPLOYEE
         */
        Employee employee = Employee.builder()
                .name(request.getName())
                .email(request.getEmail())
                .department(request.getDepartment())
                .user(user)
                .build();

        employeeRepository.save(employee);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Employee registered successfully");
    }
}