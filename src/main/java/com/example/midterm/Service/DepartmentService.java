package com.example.midterm.Service;

import com.example.midterm.Dto.DepartmentDto;

import java.util.List;

public interface DepartmentService {
    List<DepartmentDto> getAll();
    DepartmentDto getById(Long id);
    DepartmentDto addDepartment(DepartmentDto departmentDto);
    DepartmentDto updateDepartment(Long id,DepartmentDto departmentDto);
}
