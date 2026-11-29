package com.example.employee_management.dto;

import com.example.employee_management.entity.Employee.Role;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class EmployeeRes {
    private Long id;
    private String name;
    private Role role;
    private String username;
    private String email;
    private LocalDate dob;
    private String photo;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}