package com.hiretrack.dto;

import java.util.Map;
import com.hiretrack.enums.ApplicationStatus;
import com.hiretrack.enums.WorkMode;

public record ApplicationStatsResponse(
    long total,
    Map<ApplicationStatus, Long> byStatus,
    Map<WorkMode, Long> byWorkMode,
    double responseRate
) {

}