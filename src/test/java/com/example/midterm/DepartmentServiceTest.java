package com.example.midterm;

import com.example.midterm.Dto.DepartmentDto;
import com.example.midterm.Service.DepartmentService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
public class DepartmentServiceTest {

    @Autowired
    private DepartmentService departmentService;

    @Test
    void getAllTest() {
        List<DepartmentDto> list = departmentService.getAll();
        Assertions.assertNotNull(list);
        Assertions.assertNotEquals(0, list.size());
        for (DepartmentDto dto : list) {
            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getDtoName());
        }
    }

    @Test
    void getByIdTest() {
        List<DepartmentDto> all = departmentService.getAll();
        if (all.isEmpty()) return;
        Random random = new Random();
        Long id = all.get(random.nextInt(all.size())).getId();
        DepartmentDto dto = departmentService.getById(id);
        Assertions.assertNotNull(dto);
        Assertions.assertEquals(id, dto.getId());
    }

    @Test
    void addDepartmentTest() {
        DepartmentDto dto = new DepartmentDto();
        dto.setDtoName("New Department");
        DepartmentDto created = departmentService.addDepartment(dto);
        Assertions.assertNotNull(created);
        Assertions.assertNotNull(created.getId());
        Assertions.assertEquals(dto.getDtoName(), created.getDtoName());
        DepartmentDto found = departmentService.getById(created.getId());
        Assertions.assertEquals(found.getDtoName(), created.getDtoName());
    }

    @Test
    void updateDepartmentTest() {
        DepartmentDto dto = new DepartmentDto();
        dto.setDtoName("Temp Department");
        DepartmentDto created = departmentService.addDepartment(dto);
        DepartmentDto updateDto = new DepartmentDto();
        updateDto.setDtoName("Updated Department");
        DepartmentDto updated = departmentService.updateDepartment(created.getId(), updateDto);
        Assertions.assertNotNull(updated);
        Assertions.assertEquals("Updated Department", updated.getDtoName());
        DepartmentDto found = departmentService.getById(created.getId());
        Assertions.assertEquals("Updated Department", found.getDtoName());
    }
}
