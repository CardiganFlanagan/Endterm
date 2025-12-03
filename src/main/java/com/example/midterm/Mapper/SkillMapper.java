package com.example.midterm.Mapper;


import com.example.midterm.Dto.SkillDto;
import com.example.midterm.Dto.UserDto;
import com.example.midterm.Model.Skill;
import com.example.midterm.Model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SkillMapper {
    @Mapping(target = "dtoCode",source = "code")
    SkillDto toDto(Skill skill);

    @Mapping(target = "code",source = "dtoCode")
    Skill toEntity(SkillDto skillDto);

    List<SkillDto> toDtoList(List<Skill> skillEntityList);

}
