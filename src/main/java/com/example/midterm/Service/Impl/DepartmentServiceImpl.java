package com.example.midterm.Service.Impl;

import com.example.midterm.Dto.DepartmentDto;
import com.example.midterm.Mapper.DepartmentMapper;
import com.example.midterm.Model.Department;
import com.example.midterm.Repository.DepartmentRepository;
import com.example.midterm.Service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentMapper departmentMapper;
    private final DepartmentRepository departmentRepository;

    @Override
    public List<DepartmentDto> getAll(){
        return departmentMapper.toDtoList(departmentRepository.findAll());
    }

    @Override
    public DepartmentDto getById(Long id){
        return departmentMapper.toDto(departmentRepository.findById(id).orElseThrow());
    }
    @Override
    public DepartmentDto addDepartment(DepartmentDto departmentDto){
        Department department = departmentMapper.toEntity(departmentDto);
        Department saved = departmentRepository.save(department);
        return departmentMapper.toDto(saved);
    }

    @Override
    public DepartmentDto updateDepartment(Long id,DepartmentDto departmentDto){
        Department department = departmentMapper.toEntity(departmentDto);
        department.setId(id);
        department.setName(departmentDto.getDtoName());
        Department updated = departmentRepository.save(department);
        return departmentMapper.toDto(updated);
    }
}
