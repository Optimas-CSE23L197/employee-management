package com.example.employee_management.mapper;

import com.example.employee_management.dto.EmployeeReq;
import com.example.employee_management.dto.EmployeeRes;
import com.example.employee_management.entity.Employee;

public class EmployeeMapper {

    public static Employee toEntity(EmployeeReq req) {
        Employee employee = new Employee();

        employee.setName(req.getName());
        employee.setRole(req.getRole());
        employee.setUsername(req.getUsername());
        employee.setPassword(req.getPassword());
        employee.setEmail(req.getEmail());
        employee.setDob(req.getDob());
        employee.setPhoto(req.getPhoto());

        return employee;
    }

    public static EmployeeRes toResponse(Employee employee) {
        EmployeeRes res = new EmployeeRes();

        res.setId(employee.getId());
        res.setName(employee.getName());
        res.setRole(employee.getRole());
        res.setUsername(employee.getUsername());
        res.setEmail(employee.getEmail());
        res.setDob(employee.getDob());
        res.setPhoto(employee.getPhoto());
        res.setCreatedAt(employee.getCreatedAt());
        res.setUpdatedAt(employee.getUpdatedAt());

        return res;
    }
}
