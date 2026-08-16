package com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.dto;

import com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.annotation.EmployeeRoleValidation;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {

    private Long id;

    @NotBlank(message = "Name can not be blank")
    @Size(min = 3, max = 10, message = "Name should be between 3 to 10 characters")
    private String name;

    @Email(message = "Please use a valid email")
    private String email;

    @Min(value = 18, message = "Employee's age cannot be less than 18")
    @Max(value = 60, message = "Employee's age cannot be more than 60")
    private Integer age;

    @NotBlank(message = "Role can not be blank")
//    @Pattern(regexp = "^(ADMIN|USER)$", message = "Role can be ADMIN or USER")
    @EmployeeRoleValidation
    private String role;// ADMIN/BO/USER

    @PastOrPresent(message = "Date of joining can not be of future")
    private LocalDate joiningDate;

    @AssertTrue(message = "Should be true")
    private Boolean isActive;

    @NotNull(message = "Salary can not be null")
    @Positive(message = "Salary can not be negative")
    @Digits(integer = 6, fraction = 2, message = "Salary can be more than 6 digit & should have max 2 place after decimal")
    @DecimalMin(value = "9999.99")
    @DecimalMax(value = "999999.9")
    private BigDecimal salary;

}
