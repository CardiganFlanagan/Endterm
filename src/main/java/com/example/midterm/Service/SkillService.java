package com.example.midterm.Service;

import com.example.midterm.Dto.SkillDto;

import java.util.List;

public interface SkillService {
    List<SkillDto> getAll();
    SkillDto getById(Long id);
    SkillDto addSkill(SkillDto skillDto);
    SkillDto updateSkill(Long id,SkillDto skillDto);
}
