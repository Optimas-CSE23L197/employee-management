package com.example.employee_management.dto;

import com.example.employee_management.entity.Employee.Role;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class EmployeeReq {
    private String name;
    private Role role;
    private String username;
    private String password;
    private String email;
    private LocalDate dob;
    private String photo;
}