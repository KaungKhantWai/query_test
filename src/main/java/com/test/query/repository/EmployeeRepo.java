package com.test.query.repository;

import com.test.query.dto.EmployeeDepartmentResponseDTO;
import com.test.query.dto.TopPaidEmployeeResponseDTO;
import com.test.query.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {

    @Query("SELECT new com.test.query.dto.EmployeeDepartmentResponseDTO(e.employeeName, e.department.departmentName) FROM Employee e")
    List<EmployeeDepartmentResponseDTO> getAllEmployeesWithDepartment();

    @Query("SELECT new com.test.query.dto.TopPaidEmployeeResponseDTO(e.employeeName, e.employeeSalary, e.department.departmentName) FROM Employee e ORDER BY e.employeeSalary DESC")
    List<TopPaidEmployeeResponseDTO> findTop3HighPaidEmployee(Pageable pageable);

    @Query("SELECT e FROM Employee e WHERE SIZE(e.projects) > 2")
    List<Employee> findEmployeeWithMoreThanTwoProjects();
}
