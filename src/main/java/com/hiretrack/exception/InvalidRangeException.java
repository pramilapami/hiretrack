package com.hiretrack.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidRangeException extends RuntimeException{
    public InvalidRangeException(Integer days) {
        super("Invalid days range: given (" + days + ") days cannot be greater than maximum of (365) or less than (1).");
    }
}