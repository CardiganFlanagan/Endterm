package com.example.midterm;

import com.example.midterm.Dto.SkillDto;
import com.example.midterm.Service.SkillService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
public class SkillServiceTest {

    @Autowired
    private SkillService skillService;

    @Test
    void getAllTest() {
        List<SkillDto> list = skillService.getAll();
        Assertions.assertNotNull(list);
        Assertions.assertNotEquals(0, list.size());
        for (SkillDto dto : list) {
            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getName());
            Assertions.assertNotNull(dto.getDtoCode());
        }
    }

    @Test
    void getByIdTest() {
        List<SkillDto> all = skillService.getAll();
        if (all.isEmpty()) return;
        Random random = new Random();
        Long id = all.get(random.nextInt(all.size())).getId();

        SkillDto dto = skillService.getById(id);
        Assertions.assertNotNull(dto);
        Assertions.assertEquals(id, dto.getId());
        Assertions.assertThrows(Exception.class, () -> skillService.getById(-1L));
    }

    @Test
    void addSkillTest() {
        SkillDto dto = new SkillDto();
        dto.setDtoCode("PY");
        dto.setName("Python Programming");

        SkillDto created = skillService.addSkill(dto);
        Assertions.assertNotNull(created);
        Assertions.assertNotNull(created.getId());
        Assertions.assertEquals(dto.getName(), created.getName());
        Assertions.assertEquals(dto.getDtoCode(), created.getDtoCode());

        SkillDto found = skillService.getById(created.getId());
        Assertions.assertEquals(found.getName(), created.getName());
    }

    @Test
    void updateSkillTest() {
        SkillDto dto = new SkillDto();
        dto.setDtoCode("JS");
        dto.setName("JavaScript");

        SkillDto created = skillService.addSkill(dto);
        SkillDto updateDto = new SkillDto();
        updateDto.setDtoCode("JSX");
        updateDto.setName("JavaScript Updated");

        SkillDto updated = skillService.updateSkill(created.getId(), updateDto);
        Assertions.assertNotNull(updated);
        Assertions.assertEquals("JSX", updated.getDtoCode());
        Assertions.assertEquals("JavaScript Updated", updated.getName());
        SkillDto found = skillService.getById(created.getId());
        Assertions.assertEquals(found.getName(), "JavaScript Updated");
    }
}
