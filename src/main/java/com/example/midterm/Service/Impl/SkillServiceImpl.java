package com.example.midterm.Service.Impl;

import com.example.midterm.Dto.SkillDto;
import com.example.midterm.Mapper.SkillMapper;
import com.example.midterm.Model.Skill;
import com.example.midterm.Repository.SkillRepository;
import com.example.midterm.Service.SkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class SkillServiceImpl implements SkillService {
    private final SkillMapper skillMapper;
    private final SkillRepository skillRepository;

    @Override
    public List<SkillDto> getAll(){
        return skillMapper.toDtoList(skillRepository.findAll());
    }

    @Override
    public SkillDto getById(Long id){
        return skillMapper.toDto(skillRepository.findById(id).orElseThrow());
    }

    @Override
    public SkillDto addSkill(SkillDto skillDto){
        Skill skill = skillMapper.toEntity(skillDto);
        Skill saved = skillRepository.save(skill);
        return skillMapper.toDto(saved);
    }

    @Override
    public SkillDto updateSkill(Long id, SkillDto skillDto){
        Skill skill = skillMapper.toEntity(skillDto);
        skill.setId(id);
        skill.setName(skillDto.getName());
        skill.setCode(skillDto.getDtoCode());
        Skill updated = skillRepository.save(skill);
        return skillMapper.toDto(updated);
    }
}
