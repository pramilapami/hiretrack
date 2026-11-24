package com.hiretrack.dto;

import com.hiretrack.enums.ApplicationStatus;
import com.hiretrack.enums.WorkMode;
import com.hiretrack.entity.Application;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record ApplicationResponse(
    Long id,
    String companyName,
    String jobTitle,
    String location,
    WorkMode workMode,
    ApplicationStatus status,
    Integer salaryMin,
    Integer salaryMax,
    LocalDate dateApplied,
    String source,
    String notes,
    LocalDateTime createdAt
) {
    public static ApplicationResponse fromEntity(Application application) {
        return new ApplicationResponse(
                application.getId(),
                application.getCompanyName(),
                application.getJobTitle(),
                application.getLocation(),
                application.getWorkMode(),
                application.getStatus(),
                application.getSalaryMin(),
                application.getSalaryMax(),
                application.getDateApplied(),
                application.getSource(),
                application.getNotes(),
                application.getCreatedAt()
        );
    }
}