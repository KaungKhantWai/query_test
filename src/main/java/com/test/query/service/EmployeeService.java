package com.test.query.service;

import com.test.query.dto.*;
import com.test.query.entity.Department;
import com.test.query.entity.Employee;
import com.test.query.entity.Project;
import com.test.query.exception.ResourceNotFoundException;
import com.test.query.repository.DepartmentRepo;
import com.test.query.repository.EmployeeRepo;
import com.test.query.repository.ProjectRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    private DepartmentRepo departmentRepo;

    @Autowired
    private ProjectRepo projectRepo;

    public List<EmployeeResponseDTO> getAllEmployees() {
        List<Employee> employees = employeeRepo.findAll();

        return employees.stream().map(this::toResponse).collect(Collectors.toUnmodifiableList());
    }

    public List<EmployeeDepartmentResponseDTO> getAllEmployeesWithDepartment() {
        return employeeRepo.getAllEmployeesWithDepartment();
    }

    public List<TopPaidEmployeeResponseDTO> getTo3HighPaidEmployee() {
        return employeeRepo.findTop3HighPaidEmployee(PageRequest.of(0,3));
    }

    public EmployeeResponseDTO getEmployeeById(Long id) {
        Employee employee = employeeRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        return toResponse(employee);
    }

    public List<EmployeeProjectResponseDTO> getEmployeeMoreThanTwoProjects() {
        List<Employee> employees =  employeeRepo.findEmployeeWithMoreThanTwoProjects();

        return employees.stream().map(this::toResponseEmployeeProject).collect(Collectors.toUnmodifiableList());
    }

    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO request) {
        Employee employee = new Employee();

        employee.setEmployeeName(request.employeeName());
        employee.setEmployeeSalary(request.employeeSalary());

        Employee saved = employeeRepo.save(employee);

        return toResponse(saved);
    }

    public EmployeeDepartmentResponseDTO createEmployeeDepartment(EmployeeDepartmentRequestDTO request) {

        Department department = departmentRepo.findById(request.departmentId()).orElseThrow(() -> new ResourceNotFoundException("Department not found."));

        Employee employee = new Employee();
        employee.setEmployeeName(request.employeeName());
        employee.setDepartment(department);

        Employee saved = employeeRepo.save(employee);

        return toResponseEmployeeDepartment(saved);
    }

    public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO request) {
        Employee employee = employeeRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        employee.setEmployeeName(request.employeeName());
        employee.setEmployeeSalary(request.employeeSalary());

        Employee updated = employeeRepo.save(employee);

        return toResponse(updated);
    }

    public EmployeeDepartmentResponseDTO updateEmployeeDepartment(Long id, EmployeeDepartmentRequestDTO request) {

        Department department = departmentRepo.findById(request.departmentId()).orElseThrow(() -> new ResourceNotFoundException("Department not found."));

        Employee employee = employeeRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        employee.setDepartment(department);

        Employee updated = employeeRepo.save(employee);

        return toResponseEmployeeDepartment(updated);
    }

    public EmployeeProjectResponseDTO updateEmployeeProject(Long id,EmployeeProjectRequestDTO request) {
        Employee employee = employeeRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        List<Project> projects = projectRepo.findAllById(request.projectIds());

        employee.setProjects(projects);

        Employee updated = employeeRepo.save(employee);

        return toResponseEmployeeProject(updated);
    }

    public void deleteEmployee(Long id) {
        Employee employee = employeeRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        employeeRepo.delete(employee);
    }

    private EmployeeResponseDTO toResponse(Employee employee) {
        return new EmployeeResponseDTO(employee.getEmployeeName(), employee.getEmployeeSalary());
    }

    private EmployeeDepartmentResponseDTO toResponseEmployeeDepartment(Employee employee) {
        return new EmployeeDepartmentResponseDTO(
                employee.getEmployeeName(),
                employee.getDepartment().getDepartmentName()
        );
    }

    private EmployeeProjectResponseDTO toResponseEmployeeProject(Employee employee) {

        List<String> projectNames = employee.getProjects().stream()
                .map(Project::getProjectName)
                .toList();

        return new EmployeeProjectResponseDTO(
                employee.getEmployeeName(),
                projectNames
        );
    }
}
