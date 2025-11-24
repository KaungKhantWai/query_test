package com.test.query.dto;

import java.util.List;

public record EmployeeProjectResponseDTO(String employeeName, List<String> projectName) {
}
