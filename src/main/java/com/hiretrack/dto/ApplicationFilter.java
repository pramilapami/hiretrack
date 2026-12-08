package com.hiretrack.dto;

import com.hiretrack.enums.ApplicationStatus;
import com.hiretrack.enums.WorkMode;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record ApplicationFilter(
    java.util.List<ApplicationStatus> status,
    WorkMode workMode,
    String companyName,
    LocalDate startDate,
    LocalDate endDate,
    Integer minSalary,
    LocalDateTime statusChangedAt
) {

}