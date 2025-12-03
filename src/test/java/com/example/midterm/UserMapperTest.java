package com.example.midterm;

import com.example.midterm.Dto.UserDto;
import com.example.midterm.Mapper.UserMapper;
import com.example.midterm.Model.Department;
import com.example.midterm.Model.Permission;
import com.example.midterm.Model.Skill;
import com.example.midterm.Model.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.parameters.P;

import java.util.List;
import java.util.Set;

@SpringBootTest
public class UserMapperTest {
    @Autowired
    private UserMapper userMapper;

    @Test
    void convertEntityToDtoTest(){
        Department department = new Department();
        department.setId(1L);
        department.setName("IT");

        Skill skill1 = new Skill(1L, "JAVA", "Java Programming");
        Skill skill2 = new Skill(2L, "SQL", "Database Management");
        Set<Skill> skills = Set.of(skill1, skill2);
        Permission permission1 = new Permission(1L,"USER");
        Permission permission2= new Permission(2L,"ADMIN");
        List<Permission> permissions= List.of(permission1,permission2);

        User user = new User(1L,"Danil",20,"Deniel","shegaidanil@mail.ru","SH","USER","Male",department,skills,permissions);

        UserDto dtoUser = userMapper.toDto(user);

        Assertions.assertNotNull(dtoUser);
        Assertions.assertNotNull(dtoUser.getId());
        Assertions.assertNotNull(dtoUser.getName());
        Assertions.assertNotNull(dtoUser.getAge());
        Assertions.assertNotNull(dtoUser.getDtoBio());
        Assertions.assertNotNull(dtoUser.getDepartment());
        Assertions.assertNotNull(dtoUser.getSkills());

        Assertions.assertEquals(user.getId(),dtoUser.getId());
        Assertions.assertEquals(user.getName(), dtoUser.getName());
        Assertions.assertEquals(user.getAge(), dtoUser.getAge());
        Assertions.assertEquals(user.getUserBio(), dtoUser.getDtoBio());
        Assertions.assertEquals(user.getDepartment(), dtoUser.getDepartment());
        Assertions.assertEquals(user.getSkills(), dtoUser.getSkills());
    }

    @Test
    void convertDtoToEntityTest(){
        Department department = new Department();
        department.setId(1L);
        department.setName("IT");

        Skill skill1 = new Skill(1L, "JAVA", "Java Programming");
        Skill skill2 = new Skill(2L, "SQL", "Database Management");
        Set<Skill> skills = Set.of(skill1, skill2);

        UserDto dtoUser = new UserDto(1L, "Danil", 20, "Yes", department, skills);
        User entityUser = userMapper.toEntity(dtoUser);

        Assertions.assertNotNull(entityUser);
        Assertions.assertNotNull(entityUser.getId());
        Assertions.assertNotNull(entityUser.getName());
        Assertions.assertNotNull(entityUser.getAge());
        Assertions.assertNotNull(entityUser.getUserBio());
        Assertions.assertNotNull(entityUser.getDepartment());
        Assertions.assertNotNull(entityUser.getSkills());

        Assertions.assertEquals(dtoUser.getId(), entityUser.getId());
        Assertions.assertEquals(dtoUser.getName(), entityUser.getName());
        Assertions.assertEquals(dtoUser.getAge(), entityUser.getAge());
        Assertions.assertEquals(dtoUser.getDtoBio(), entityUser.getUserBio());
        Assertions.assertEquals(dtoUser.getDepartment(), entityUser.getDepartment());
        Assertions.assertEquals(dtoUser.getSkills(), entityUser.getSkills());
    }
}