package com.hiretrack.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidSalaryRangeException extends RuntimeException {
    public InvalidSalaryRangeException(Integer min, Integer max) {
        super("Invalid salary range: minimum salary (" + min + ") cannot be greater than maximum salary (" + max + ").");
    }
}