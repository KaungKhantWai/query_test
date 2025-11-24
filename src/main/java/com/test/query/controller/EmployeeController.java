package com.test.query.controller;

import com.test.query.dto.*;
import com.test.query.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees() {
        List<EmployeeResponseDTO> employees = employeeService.getAllEmployees();

        return ResponseEntity.ok(employees);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(@PathVariable Long id) {

        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    @GetMapping("/with-department")
    public ResponseEntity<List<EmployeeDepartmentResponseDTO>> getAllEmployeesWithDepartment() {
        return ResponseEntity.ok(employeeService.getAllEmployeesWithDepartment());
    }

    @GetMapping("/top-paid")
    public ResponseEntity<List<TopPaidEmployeeResponseDTO>> getTop3HighPaidEmployee(){
        return ResponseEntity.ok(employeeService.getTo3HighPaidEmployee());
    }

    @GetMapping("/more-than-2-projects")
    public ResponseEntity<List<EmployeeProjectResponseDTO>> getEmployeeMoreThanTwoProjects() {
        return ResponseEntity.ok(employeeService.getEmployeeMoreThanTwoProjects());
    }

    @PostMapping("/create")
    public ResponseEntity<EmployeeResponseDTO> createEmployee(@RequestBody EmployeeRequestDTO request) {
        EmployeeResponseDTO employee = employeeService.createEmployee(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(employee);
    }

    @PostMapping("/create/with-department")
    public ResponseEntity<EmployeeDepartmentResponseDTO> createEmployeeDepartment(@RequestBody EmployeeDepartmentRequestDTO request) {
        EmployeeDepartmentResponseDTO employee = employeeService.createEmployeeDepartment(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(employee);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(@PathVariable Long id, @RequestBody EmployeeRequestDTO request) {
        EmployeeResponseDTO employee = employeeService.updateEmployee(id, request);

        return ResponseEntity.ok(employee);
    }

    @PutMapping("/update/{id}/with-department")
    public ResponseEntity<EmployeeDepartmentResponseDTO> updateEmployeeDepartment(@PathVariable Long id, @RequestBody EmployeeDepartmentRequestDTO request) {
        EmployeeDepartmentResponseDTO employee = employeeService.updateEmployeeDepartment(id, request);

        return ResponseEntity.ok(employee);
    }

    @PutMapping("/update/{id}/with-project")
    public ResponseEntity<EmployeeProjectResponseDTO> updateEmployeeProject(@PathVariable Long id, @RequestBody EmployeeProjectRequestDTO request) {
        EmployeeProjectResponseDTO employee = employeeService.updateEmployeeProject(id, request);

        return ResponseEntity.ok(employee);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);

        return ResponseEntity.ok("Employee deleted successfully.");
    }
}
