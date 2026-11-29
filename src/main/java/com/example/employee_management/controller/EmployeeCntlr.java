package com.example.employee_management.controller;

import com.example.employee_management.dto.EmployeeReq;
import com.example.employee_management.dto.EmployeeRes;
import com.example.employee_management.exception.DuplicateResourceException;
import com.example.employee_management.exception.ResourceNotFoundException;
import com.example.employee_management.service.EmployeeService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
@CrossOrigin(origins = "*")
public class EmployeeCntlr {

    private final EmployeeService employeeService;

    public EmployeeCntlr(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Get employees list
    @GetMapping
    public ResponseEntity<List<EmployeeRes>> getEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    // Get single employee
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeRes> getEmployee(@PathVariable Long id) throws ResourceNotFoundException {
        return ResponseEntity.ok(employeeService.getEmployee(id));
    }

    // Create employee
    @PostMapping
    public ResponseEntity<EmployeeRes> createEmployee(
            @RequestBody EmployeeReq req) throws DuplicateResourceException {

        EmployeeRes employee = employeeService.registerEmployee(req);

        return ResponseEntity.status(HttpStatus.CREATED).body(employee);
    }

    // Update employee
    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeRes> updateEmployee(
            @PathVariable Long id,
            @RequestBody EmployeeReq req) throws ResourceNotFoundException, DuplicateResourceException {

        return ResponseEntity.ok(employeeService.updateEmployee(id, req));
    }

    // Delete employee
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) throws ResourceNotFoundException {

        employeeService.deleteEmployee(id);

        return ResponseEntity.noContent().build();
    }
}