package com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.controller;

import com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.dto.EmployeeDTO;
import com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.exception.ResourceNotFoundException;
import com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

//@Controller// does not have @ResponseBody, so every method need to have @ResponseBody
@RestController// already has @ResponseBody means all method in the Controller will return JSON/XML directly to the response body (Conversion is done by Jackson library, already installed via spring boot starter web).
@RequestMapping(path = "/employee")
public class EmployeeController {

    private final EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @GetMapping(path = "/getMessage")
    public String getMySecretMessage() {
        return "My Message: You are in EmployeeController";
    }

    @PostMapping(path = "/create")
    public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody @Valid EmployeeDTO employeeDTO) {
        EmployeeDTO employee = employeeService.save(employeeDTO);
        return new ResponseEntity<>(employee, HttpStatus.CREATED);
    }

    @GetMapping(path = "/get/employeeList")
    public List<EmployeeDTO> getAllEmployees() {
        return employeeService.findAll();
    }

    @GetMapping(path = "/get/details/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable(name = "employeeId") Long id) {
        Optional<EmployeeDTO> employee = employeeService.findById(id);
        return employee
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("Employee Not Found by id: " + id));
    }

//    // to handle exception of this particular class
//    @ExceptionHandler(NoSuchElementException.class)// this will handle NoSuchElementException in this controller
//    public ResponseEntity<String> employeeNotFoundException(NoSuchElementException e) {
//        return new ResponseEntity<>("Employee not found!", HttpStatus.NOT_FOUND);
//    }
    // now the exception will be handled globally

    @PutMapping(path = "/update/{employeeId}")
    public EmployeeDTO updateEmployeeById(@PathVariable(name = "employeeId") Long id, @RequestBody EmployeeDTO employeeDTO) {
        return employeeService.updateEmployeeById(id, employeeDTO);
    }

    @PatchMapping(path = "/update/{employeeId}")
    public EmployeeDTO updateEmployeeDetail(@PathVariable(name = "employeeId") Long id, @RequestBody Map<String, Object> updates) {
        return employeeService.updateEmployeeDetail(id, updates);
    }

    @DeleteMapping(path = "/delete/{employeeId}")
    public boolean deleteEmployeeById(@PathVariable(name = "employeeId") Long id) {
        return employeeService.deleteById(id);
    }

}
