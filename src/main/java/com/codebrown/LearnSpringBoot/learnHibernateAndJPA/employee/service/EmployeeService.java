package com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.service;

import com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.dto.EmployeeDTO;
import com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.entity.EmployeeEntity;
import com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.repository.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public EmployeeDTO save(EmployeeDTO employeeDTO) {
        EmployeeEntity savedEmployee = employeeRepository.save(modelMapper.map(employeeDTO, EmployeeEntity.class));
        return modelMapper.map(savedEmployee, EmployeeDTO.class);
    }

    public List<EmployeeDTO> findAll() {
        List<EmployeeEntity> employeeEntityList = employeeRepository.findAll();
        return employeeEntityList
                .stream()
                .map(employee -> modelMapper.map(employee, EmployeeDTO.class))
                .collect(Collectors.toList());
    }

    public Optional<EmployeeDTO> findById(Long id) {
//        EmployeeEntity employee = employeeRepository.findById(id).orElse(null);
//        return modelMapper.map(employee, EmployeeDTO.class);

        return employeeRepository.findById(id)
                .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDTO.class));
    }

    public EmployeeDTO updateEmployeeById(Long id, EmployeeDTO employeeDTO) {
        EmployeeEntity employeeEntity = modelMapper.map(employeeDTO, EmployeeEntity.class);
        employeeEntity.setId(id);
        employeeEntity = employeeRepository.save(employeeEntity);
        return modelMapper.map(employeeEntity, EmployeeDTO.class);
    }

    private boolean employeeExistWithId(Long id) {
        return employeeRepository.existsById(id);
    }

    public EmployeeDTO updateEmployeeDetail(Long id, Map<String, Object> updates) {
        boolean employeeExist = employeeExistWithId(id);
        if (!employeeExist) return null;

        EmployeeEntity employee = employeeRepository.findById(id).orElse(null);
        if (employee == null) return null;

        return new EmployeeDTO();
    }

    public boolean deleteById(Long id) {
        boolean employeeExist = employeeExistWithId(id);
        if (!employeeExist) return false;
        employeeRepository.deleteById(id);
        return true;
    }



}
