package com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.advice;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.util.List;

//@Getter
//@Setter
@Data// gives Getter & Setter
@Builder
public class APIError {

    private HttpStatus status;
    private String message;
    private List<String> subErrors;

}

