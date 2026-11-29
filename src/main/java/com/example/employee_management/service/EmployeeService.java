package com.example.employee_management.service;

import com.example.employee_management.dto.EmployeeReq;
import com.example.employee_management.dto.EmployeeRes;
import com.example.employee_management.entity.Employee;
import com.example.employee_management.exception.DuplicateResourceException;
import com.example.employee_management.exception.ResourceNotFoundException;
import com.example.employee_management.mapper.EmployeeMapper;
import com.example.employee_management.repository.EmployeeRepo;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepo employeeRepo;

    public EmployeeService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    // Get All Employees
    public List<EmployeeRes> getAllEmployees() {
        return employeeRepo.findAll()
                .stream()
                .map(EmployeeMapper::toResponse)
                .toList();
    }

    // Get Employee
    public EmployeeRes getEmployee(Long id) throws ResourceNotFoundException {

        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with ID: " + id));

        return EmployeeMapper.toResponse(employee);
    }

    // Register New Employee
    public EmployeeRes registerEmployee(EmployeeReq req) throws DuplicateResourceException {

        if (employeeRepo.existsByUsername(req.getUsername())) {
            throw new DuplicateResourceException(
                    "Username already exists: " + req.getUsername());
        }

        if (req.getEmail() != null && employeeRepo.existsByEmail(req.getEmail())) {
            throw new DuplicateResourceException(
                    "Email already exists: " + req.getEmail());
        }

        Employee employee = EmployeeMapper.toEntity(req);

        Employee newEmp = employeeRepo.save(employee);

        return EmployeeMapper.toResponse(newEmp);
    }

    // Edit Employee
    public EmployeeRes updateEmployee(Long id, EmployeeReq req) throws ResourceNotFoundException, DuplicateResourceException {

        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with ID: " + id));

        if (!employee.getUsername().equals(req.getUsername())
                && employeeRepo.existsByUsername(req.getUsername())) {
            throw new DuplicateResourceException("Username already exists");
        }

        if (req.getEmail() != null
                && !req.getEmail().equals(employee.getEmail())
                && employeeRepo.existsByEmail(req.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }

        employee.setName(req.getName());
        employee.setRole(req.getRole());
        employee.setUsername(req.getUsername());
        employee.setEmail(req.getEmail());
        employee.setDob(req.getDob());
        employee.setPhoto(req.getPhoto());

        Employee updateEmp = employeeRepo.save(employee);

        return EmployeeMapper.toResponse(updateEmp);
    }

    // Delete Employee
    public void deleteEmployee(Long id) throws ResourceNotFoundException {

        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with ID: " + id));

        employeeRepo.delete(employee);
    }
}