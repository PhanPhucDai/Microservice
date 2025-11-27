package com.Microservice.CommonService.Advice;

import com.Microservice.CommonService.Model.ErrorMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class ExceptionAdvice {


    @ExceptionHandler
    public ResponseEntity<ErrorMessage> responseEntity(Exception ex) {
        return new ResponseEntity<>(new ErrorMessage("9999", ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Map<String, String>> responseEntity(MethodArgumentNotValidException ex) {
        Map<String, String> exeps = new HashMap<>();
        ex.getAllErrors().forEach(exp -> {
            String keySet = ((FieldError) exp).getField();
            String mesageSet = ((FieldError) exp).getDefaultMessage();
            exeps.put(keySet, mesageSet);
        });

        return new ResponseEntity<>(exeps, HttpStatus.BAD_REQUEST);
    }
}
