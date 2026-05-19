package com.trysol.handler;

import com.trysol.handler.exception.StudentException;
import com.trysol.model.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class StudentExceptionHandler {

    @ExceptionHandler(StudentException.class)
    public ResponseEntity<Response<?>> studentException(StudentException studentException) {

        return new ResponseEntity<>(Response.builder()
                .errorMessage(studentException.getMessage())
                .build(), HttpStatus.NOT_FOUND);
    }

}
