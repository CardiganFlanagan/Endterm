package com.example.midterm;

import com.example.midterm.Dto.SkillDto;
import com.example.midterm.Mapper.SkillMapper;
import com.example.midterm.Model.Skill;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SkillMapperTest {
    @Autowired
    private SkillMapper skillMapper;

    @Test
    void convertEntityToDtoTest() {
        Skill skill = new Skill(1L, "JAVA", "Java Programming");

        SkillDto dto = skillMapper.toDto(skill);

        Assertions.assertNotNull(dto);
        Assertions.assertEquals(skill.getId(), dto.getId());
        Assertions.assertEquals(skill.getCode(), dto.getDtoCode());
        Assertions.assertEquals(skill.getName(), dto.getName());
    }

    @Test
    void convertDtoToEntityTest() {
        SkillDto dto = new SkillDto(2L, "SQL", "Database Management");

        Skill skill = skillMapper.toEntity(dto);

        Assertions.assertNotNull(skill);
        Assertions.assertEquals(dto.getId(), skill.getId());
        Assertions.assertEquals(dto.getDtoCode(), skill.getCode());
        Assertions.assertEquals(dto.getName(), skill.getName());
    }
}
