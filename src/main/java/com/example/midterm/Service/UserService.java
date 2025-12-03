package com.example.midterm.Service;


import com.example.midterm.Dto.UserDto;

import java.util.List;

public interface UserService {
    List<UserDto> getAll();
    UserDto getById(Long id);
    UserDto addUser(UserDto userDto);
    UserDto updateUser(Long id, UserDto userDto);
    boolean deleteUser(Long id);
}
