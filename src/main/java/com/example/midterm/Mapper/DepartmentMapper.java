package com.example.midterm.Mapper;


import com.example.midterm.Dto.DepartmentDto;
import com.example.midterm.Dto.UserDto;
import com.example.midterm.Model.Department;
import com.example.midterm.Model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {
    @Mapping(target = "dtoName",source = "name")
    DepartmentDto toDto(Department department);

    @Mapping(target = "name",source = "dtoName")
    Department toEntity(DepartmentDto departmentDto);

    List<DepartmentDto> toDtoList(List<Department> departmentEntityList);
}
