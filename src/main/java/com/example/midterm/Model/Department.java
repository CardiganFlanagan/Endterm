package com.example.midterm.Model;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "t_department")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
}
