package com.hiretrack.repository;

import org.springframework.data.jpa.domain.Specification;
import java.util.List;
import com.hiretrack.entity.Application;
import com.hiretrack.enums.ApplicationStatus;
import com.hiretrack.enums.WorkMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Clock;


public class ApplicationSpecification{
    private ApplicationSpecification() {
    }

    public static Specification<Application> matchesSearchText(String searchText) {
        return (root, query, cb) -> {
            if (searchText == null || searchText.isBlank()) {
                return null;
            }
            String pattern = "%" + searchText.trim().toLowerCase() + "%";
            return cb.or(
                cb.like(cb.lower(root.get("companyName")), pattern),
                cb.like(cb.lower(root.get("jobTitle")), pattern),
                cb.like(cb.lower(root.get("notes")), pattern)
            );
        };
    }

    public static Specification<Application> hasStatusIn(List<ApplicationStatus> statuses) {
        return (root, query, cb) -> {
            return (statuses == null || statuses.isEmpty()) ? null : root.get("status").in(statuses);
        };
    }
    public static Specification<Application> hasWorkMode(WorkMode workMode) {
        return (root, query, cb) -> {
            if (workMode == null) {
                return null;
            }
            return cb.and(
                cb.equal(root.get("workMode"), workMode)
            );
        };
    }
    public static Specification<Application> companyContains(String companyName) {
        return (root, query, cb) -> {
            if (companyName == null || companyName.isBlank()) {
                return null;
            }
            String pattern = "%" + companyName.trim().toLowerCase() + "%";
            return cb.and(
                cb.like(cb.lower(root.get("companyName")), pattern)
            );
        };
    }
    public static Specification<Application> appliedBetween(LocalDate dateStart, LocalDate dateEnd) {
        return (root, query, cb) -> {
            if (dateStart == null && dateEnd == null) return null;
            if (dateStart == null) return cb.lessThanOrEqualTo(root.get("dateApplied"), dateEnd);
            if (dateEnd == null)   return cb.greaterThanOrEqualTo(root.get("dateApplied"), dateStart);
            return cb.between(root.get("dateApplied"), dateStart, dateEnd);
        };
    }
    public static Specification<Application> salaryAtLeast(Integer salary) {
        return (root, query, cb) -> {
            if (salary == null) {
                return null;
            }
            return cb.and(
                cb.greaterThanOrEqualTo(root.get("salaryMax"), salary)
            );
        };
    }
    public static Specification<Application> statusChangesAt(LocalDateTime changedAt){
        return (root, query, cb) -> {
            return cb.greaterThanOrEqualTo(root.get("statusChangedAt"), changedAt);
        };
    }
}