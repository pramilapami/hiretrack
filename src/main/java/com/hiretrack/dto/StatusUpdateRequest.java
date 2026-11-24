package com.hiretrack.dto;

import jakarta.validation.constraints.NotNull;
import com.hiretrack.enums.ApplicationStatus;

public record StatusUpdateRequest(
    @NotNull(message="Status is required")
    ApplicationStatus status
){

}