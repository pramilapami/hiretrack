package com.hiretrack.dto;

import com.hiretrack.enums.ApplicationStatus;
import com.hiretrack.entity.Application;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.time.LocalDate;

public record ApplicationFollowup(
    Long id,
    String companyName,
    String jobTitle,
    ApplicationStatus status,
    LocalDateTime statusChangedAt,
    Long daysWaiting
) {
    public static ApplicationFollowup fromEntity(Application application, LocalDateTime today){
        LocalDate lastActivity = application.getStatusChangedAt().toLocalDate();
        return new ApplicationFollowup(
            application.getId(),
            application.getCompanyName(),
            application.getJobTitle(),
            application.getStatus(),
            application.getStatusChangedAt(),
            ChronoUnit.DAYS.between(lastActivity, today)
        );
    }
}