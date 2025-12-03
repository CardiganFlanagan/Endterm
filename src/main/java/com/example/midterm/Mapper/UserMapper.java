package com.example.midterm.Mapper;

import com.example.midterm.Dto.UserDto;
import com.example.midterm.Model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "dtoBio",source = "userBio")
    UserDto toDto(User user);

    @Mapping(target = "userBio",source = "dtoBio")
    User toEntity(UserDto userDto);

    List<UserDto> toDtoList(List<User> userEntityList);
}
