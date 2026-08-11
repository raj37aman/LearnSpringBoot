package com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "employee")
public class EmployeeEntity {

    @Id// mandatory for primary key in table
    @GeneratedValue(strategy = GenerationType.AUTO)// generation strategy for Id
    private Long id;
    private String name;
    private String email;
    private Integer age;
    private LocalDate joiningDate;
    private Boolean isActive;


}

