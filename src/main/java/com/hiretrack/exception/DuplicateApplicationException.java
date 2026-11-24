package com.hiretrack.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import java.time.LocalDate;

@ResponseStatus(HttpStatus.CONFLICT)
public class DuplicateApplicationException extends RuntimeException {
    public DuplicateApplicationException(String companyName, String jobTitle, LocalDate dateApplied) {
        super("Duplicate application found with company name: " + companyName + ", job title: " + jobTitle + ", date applied: " + dateApplied);
    }
}