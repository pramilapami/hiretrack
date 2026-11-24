package com.hiretrack.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import com.hiretrack.enums.ApplicationStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class InvalidStatusTransitionException extends RuntimeException{
    public InvalidStatusTransitionException(ApplicationStatus ex, ApplicationStatus next){
        super("Invalid status transition from " + ex + " to " + next);
    }
}