package com.test.query.repository;

import com.test.query.dto.AvgSalaryPerDeptResponseDTO;
import com.test.query.dto.DeptWithoutEmployeeResponseDTO;
import com.test.query.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DepartmentRepo extends JpaRepository<Department, Long> {
    @Query("SELECT new com.test.query.dto.AvgSalaryPerDeptResponseDTO(d.departmentName, AVG(e.employeeSalary)) FROM Department d LEFT JOIN d.employees e GROUP BY d.departmentName")
    List<AvgSalaryPerDeptResponseDTO> getAvgSalaryPerDept();

    @Query("SELECT new com.test.query.dto.DeptWithoutEmployeeResponseDTO(d.departmentName) FROM Department d LEFT JOIN d.employees e WHERE e IS NULL")
    List<DeptWithoutEmployeeResponseDTO> findDeptWithoutEmployee();
}
