package com.hiretrack.enums;

import java.util.Set;
import java.util.List;

public enum ApplicationStatus {
    APPLIED,
    SCREENING,
    INTERVIEW,
    OFFER,
    REJECTED,
    WITHDRAWN;

    public static final List<ApplicationStatus> AWAITING_RESPONSE =
            List.of(APPLIED, SCREENING, INTERVIEW);


    public boolean canMoveTo(ApplicationStatus next) {
        return switch (this) {
            case APPLIED   -> Set.of(SCREENING, REJECTED, WITHDRAWN).contains(next);
            case SCREENING -> Set.of(INTERVIEW, REJECTED, WITHDRAWN).contains(next);
            case INTERVIEW -> Set.of(OFFER, REJECTED, WITHDRAWN).contains(next);
            case OFFER     -> Set.of(REJECTED, WITHDRAWN).contains(next);
            case REJECTED, WITHDRAWN -> false;
        };
    }
}