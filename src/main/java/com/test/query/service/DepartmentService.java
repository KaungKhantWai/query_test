package com.test.query.service;

import com.test.query.dto.AvgSalaryPerDeptResponseDTO;
import com.test.query.dto.DepartmentRequestDTO;
import com.test.query.dto.DepartmentResponseDTO;
import com.test.query.dto.DeptWithoutEmployeeResponseDTO;
import com.test.query.entity.Department;
import com.test.query.exception.ResourceNotFoundException;
import com.test.query.repository.DepartmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepo departmentRepo;

    public List<DepartmentResponseDTO> getAllDepartments() {
        List<Department> department = departmentRepo.findAll();
        return department.stream().map(this::toResponse).collect(Collectors.toUnmodifiableList());
    }

    public List<AvgSalaryPerDeptResponseDTO> getAvgSalaryPerDept() {
        return departmentRepo.getAvgSalaryPerDept();
    }

    public List<DeptWithoutEmployeeResponseDTO> findDeptWithoutEmployee() {
        return departmentRepo.findDeptWithoutEmployee();
    }

    public DepartmentResponseDTO getDepartmentById(Long id) {
        Department department = departmentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return toResponse(department);
    }

    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO request) {
        Department department = new Department();
        department.setDepartmentName(request.departmentName());

        Department saved = departmentRepo.save(department);
        return toResponse(saved);
    }

    public DepartmentResponseDTO updateDepartment(Long id, DepartmentRequestDTO request) {
        Department department = departmentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        department.setDepartmentName(request.departmentName());

        Department updated = departmentRepo.save(department);
        return toResponse(updated);
    }

    public void deleteDepartment(Long id) {
        Department department = departmentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        departmentRepo.delete(department);
    }

    private DepartmentResponseDTO toResponse(Department department) {
        return new DepartmentResponseDTO(department.getDepartmentName());
    }
}
