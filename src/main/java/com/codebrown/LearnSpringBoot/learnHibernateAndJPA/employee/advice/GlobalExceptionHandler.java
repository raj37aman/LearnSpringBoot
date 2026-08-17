package com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.advice;

import com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.exception.ResourceNotFoundException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestControllerAdvice// this will handle access of all the controllers for this handler
public class GlobalExceptionHandler {

    @ExceptionHandler(NoSuchElementException.class)// will handle NoSuchElementException in all the controllers
    public ResponseEntity<APIError> resourceNotFoundException(NoSuchElementException e) {
        APIError apiError = APIError.builder().status(HttpStatus.NOT_FOUND).message("Resource not found!").build();
        return new ResponseEntity<>(apiError, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ResourceNotFoundException.class)// will handle ResourceNotFoundException in all the controllers
    public ResponseEntity<APIError> resourceNotFoundException(ResourceNotFoundException e) {
        APIError apiError = APIError.builder()
                .status(HttpStatus.NOT_FOUND)
                .message(e.getMessage())
                .build();
        return new ResponseEntity<>(apiError, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)// will handle any Exception in all the controllers other than those who are handled separately
    public ResponseEntity<APIError> handleInternalServerExceptions(Exception e) {
        APIError apiError = APIError.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .message(e.getMessage())
                .build();
        return new ResponseEntity<>(apiError, HttpStatus.INTERNAL_SERVER_ERROR);
    }
/*

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<APIError> handleInputValidationErrors(MethodArgumentNotValidException e) {

        // collecting errors default message & breaking into List
        List<String> errors = e.getAllErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .toList();

        APIError apiError = APIError
                .builder()
                .status(HttpStatus.BAD_REQUEST)
                .message("Input Validation Failed!")
                .subErrors(errors)
                .build();

        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
    }
*/

    // modifying above method to handle error response also with the generic APIResponse
    // (APIResponse also contains APIError, so we use it to display error)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<APIResponse> handleInputValidationErrors(MethodArgumentNotValidException e) {

        // collecting errors default message & breaking into List
        List<String> errors = e.getAllErrors()
                .stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .toList();

        APIError apiError = APIError
                .builder()
                .status(HttpStatus.BAD_REQUEST)
                .message("Input Validation Failed!")
                .subErrors(errors)
                .build();

        return buildAPIResponseEntity(apiError);
    }

    private ResponseEntity<APIResponse> buildAPIResponseEntity(APIError apiError) {
        return new ResponseEntity<>(new APIResponse(apiError), apiError.getStatus());
    }


}
