package com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.controller;

import com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.dto.EmployeeDTO;
import com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.entity.EmployeeEntity;
import com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@Controller// does not have @ResponseBody, so every method need to have @ResponseBody
@RestController// already has @ResponseBody means all method in the Controller will return JSON/XML directly to the response body (Conversion is done by Jackson library, already installed via spring boot starter web).
@RequestMapping(path = "/employee")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;
    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }


    @GetMapping(path = "/getMessage")
    public String getMySecretMessage() {
        return "My Message: You are in EmployeeController";
    }

    @PostMapping(path = "/create")
    public EmployeeEntity createEmployee(@RequestBody EmployeeEntity employeeEntity) {
        return employeeRepository.save(employeeEntity);
    }

    @GetMapping(path = "/get/employeeList")
    public List<EmployeeEntity> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @GetMapping(path = "/get/details/{employeeId}")
    public EmployeeEntity getEmployeeById(@PathVariable(name = "employeeId") Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

}
