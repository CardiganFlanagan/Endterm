package com.example.midterm.Service.Impl;

import com.example.midterm.Dto.UserDto;
import com.example.midterm.Mapper.UserMapper;
import com.example.midterm.Model.User;
import com.example.midterm.Repository.UserRepository;
import com.example.midterm.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;
    private final UserRepository userRepository;

    @Override
    public List<UserDto> getAll(){
        return userMapper.toDtoList(userRepository.findAll());
    }

    @Override
    public UserDto getById(Long id) {
        return userRepository.findById(id)
                .map(userMapper::toDto)
                .orElse(null);
    }

    @Override
    public UserDto addUser(UserDto userDto){
        User user = userMapper.toEntity(userDto);
        User savedUser = userRepository.save(user);
        return userMapper.toDto(savedUser);
    }

    @Override
    public UserDto updateUser(Long id, UserDto userDto){
        if(!userRepository.existsById(id)){
            return null;
        }

        User user = userMapper.toEntity(userDto);
        user.setId(id);
        user.setName(userDto.getName());
        user.setUserBio(userDto.getDtoBio());
        user.setAge(userDto.getAge());
        user.setDepartment(userDto.getDepartment());
        user.setSkills(userDto.getSkills());

        User updatedUser = userRepository.save(user);
        return userMapper.toDto(updatedUser);
    }

    @Override
    public boolean deleteUser(Long id){
        if(!userRepository.existsById(id)){
            return false;
        }
        userRepository.deleteById(id);
        return true;
    }
}