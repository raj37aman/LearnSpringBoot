package com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

public class EmployeeRoleValidator implements ConstraintValidator<EmployeeRoleValidation, String> {

    // validation logic
    @Override
    public boolean isValid(String role, ConstraintValidatorContext constraintValidatorContext) {
        List<String> roles = List.of("ADMIN", "BO", "USER");
        return roles.contains(role);
    }

}
