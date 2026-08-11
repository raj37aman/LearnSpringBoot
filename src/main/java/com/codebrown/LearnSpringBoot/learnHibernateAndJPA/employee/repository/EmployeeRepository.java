package com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.repository;

import com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {



}
