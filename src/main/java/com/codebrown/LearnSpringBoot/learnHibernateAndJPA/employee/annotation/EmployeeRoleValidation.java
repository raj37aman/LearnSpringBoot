package com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)// When this annotation should be picked up by Java
@Target({ElementType.FIELD, ElementType.PARAMETER})// which type of element this annotation is being made for
@Constraint(validatedBy = EmployeeRoleValidator.class)
public @interface EmployeeRoleValidation {// this will make the class name an annotation

    String message() default "Role can be ADMIN, USER, BO";// message when the annotation fails

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
