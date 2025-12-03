package com.example.midterm;


import com.example.midterm.Dto.DepartmentDto;
import com.example.midterm.Mapper.DepartmentMapper;
import com.example.midterm.Model.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class DepartmentMapperTest {
    @Autowired
    private DepartmentMapper departmentMapper;
    @Test
    void convertEntityToDtoTest(){
        Department department= new Department();
        department.setId(1L);
        department.setName("IT");
        DepartmentDto departmentDto= departmentMapper.toDto(department);

        Assertions.assertNotNull(departmentDto);
        Assertions.assertEquals(department.getId(),departmentDto.getId());
        Assertions.assertEquals(department.getName(),departmentDto.getDtoName());
    }

    @Test
    void convertDtoToEntityTest(){
        DepartmentDto departmentDto = new DepartmentDto(2L,"Finance");
        Department department = departmentMapper.toEntity(departmentDto);

        Assertions.assertNotNull(department);
        Assertions.assertEquals(departmentDto.getId(),department.getId());
        Assertions.assertEquals(departmentDto.getDtoName(),department.getName());
    }
}
