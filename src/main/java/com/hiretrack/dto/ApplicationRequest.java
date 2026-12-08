package com.hiretrack.dto;

import com.hiretrack.enums.ApplicationStatus;
import com.hiretrack.enums.WorkMode;
import com.hiretrack.entity.Application;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.PastOrPresent;
import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.validation.constraints.NotNull;

public record ApplicationRequest (
    @NotBlank(message = "Company name is required")
    @Size(max = 100, message = "Company name must not exceed 100 characters")
    String companyName,

    @NotBlank(message = "Job title is required")
    String jobTitle,
    String location,
    @NotNull(message = "Work mode is required")
    WorkMode workMode,
    Integer salaryMin,
    Integer salaryMax,
    @NotNull(message = "Date applied is required")
    @PastOrPresent(message = "Date applied cannot be in the future")
    LocalDate dateApplied,
    String source,
    String notes,
    LocalDateTime statusChangedAt
){
    private static String trimOrNull(String s) { return s == null ? null : s.trim(); }

    public Application toEntity(){
        return new Application(
            trimOrNull(companyName), trimOrNull(jobTitle), trimOrNull(location), workMode, ApplicationStatus.APPLIED, salaryMin, salaryMax, dateApplied, trimOrNull(source), trimOrNull(notes), statusChangedAt
        );
    }
    public Application applyTo(Application app){
        app.setCompanyName(trimOrNull(companyName));
        app.setJobTitle(trimOrNull(jobTitle));
        app.setLocation(trimOrNull(location));
        app.setWorkMode(workMode);
        app.setSalaryMin(salaryMin);
        app.setSalaryMax(salaryMax);
        app.setDateApplied(dateApplied);
        app.setSource(trimOrNull(source));
        app.setNotes(trimOrNull(notes));
        app.setStatusChangedAt(statusChangedAt);
        return app;
    }
}