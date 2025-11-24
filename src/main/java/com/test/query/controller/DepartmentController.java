package com.test.query.controller;

import com.test.query.dto.AvgSalaryPerDeptResponseDTO;
import com.test.query.dto.DepartmentRequestDTO;
import com.test.query.dto.DepartmentResponseDTO;
import com.test.query.dto.DeptWithoutEmployeeResponseDTO;
import com.test.query.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<List<DepartmentResponseDTO>> getAllDepartments() {
        List<DepartmentResponseDTO> departments = departmentService.getAllDepartments();

        return ResponseEntity.ok(departments);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponseDTO> getDepartment(@PathVariable Long id) {
        return ResponseEntity.ok(departmentService.getDepartmentById(id));
    }

    @GetMapping("/avg-salary")
    public ResponseEntity<List<AvgSalaryPerDeptResponseDTO>> getAvgSalaryPerDept() {
        List<AvgSalaryPerDeptResponseDTO> avgSalary = departmentService.getAvgSalaryPerDept();

        return ResponseEntity.ok(avgSalary);
    }

    @GetMapping("/without-employee")
    public ResponseEntity<List<DeptWithoutEmployeeResponseDTO>> findDeptWithoutEmployee() {
        List<DeptWithoutEmployeeResponseDTO> noEmployee = departmentService.findDeptWithoutEmployee();

        return ResponseEntity.ok(noEmployee);
    }

    @PostMapping("/create")
    public ResponseEntity<DepartmentResponseDTO> createDepartment(@RequestBody DepartmentRequestDTO request) {
        DepartmentResponseDTO departmentResponse = departmentService.createDepartment(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(departmentResponse);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<DepartmentResponseDTO> updateDepartment(@PathVariable Long id, @RequestBody DepartmentRequestDTO request) {
        DepartmentResponseDTO departmentResponse = departmentService.updateDepartment(id, request);

        return ResponseEntity.ok(departmentResponse);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.ok("Department deleted successfully");
    }
}
