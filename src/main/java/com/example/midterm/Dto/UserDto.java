package com.example.midterm.Dto;


import com.example.midterm.Model.Department;
import com.example.midterm.Model.Skill;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private Long id;
    private String name;
    private int age;
    private String dtoBio;
    private Department department;
    private Set<Skill> skills;
}
