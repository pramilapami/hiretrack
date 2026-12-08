package com.hiretrack.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Size;
import java.sql.Timestamp;
import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.PastOrPresent;
import org.springframework.data.annotation.CreatedDate;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;
import com.hiretrack.enums.ApplicationStatus;
import com.hiretrack.enums.WorkMode;
import lombok.*;


@Entity
@Table(
    name = "applications",
    uniqueConstraints = {
        @UniqueConstraint(name = "company_applied_for", columnNames = {"company_name", "job_title", "date_applied"})
    },
    indexes = {
        @Index(name = "idx_application_status", columnList = "status"),
        @Index(name = "idx_application_date", columnList = "date_applied"),
        @Index(name = "idx_application_company", columnList = "company_name")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Application {
    public Application(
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
            LocalDateTime statusChangedAt
    ) {
        this.companyName = companyName;
        this.jobTitle = jobTitle;
        this.location = location;
        this.workMode = workMode;
        this.status = status;
        this.salaryMin = salaryMin;
        this.salaryMax = salaryMax;
        this.dateApplied = dateApplied;
        this.source = source;
        this.notes = notes;
        this.statusChangedAt = statusChangedAt;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Size(max = 100)
    @Column(name = "company_name", nullable = false)
    private String companyName;

    @Column(name = "job_title", nullable = false)
    private String jobTitle;

    @Column(name = "location")
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(name = "work_mode", nullable = false)
    private WorkMode workMode;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ApplicationStatus status;

    @Column(name = "salary_min")
    private Integer salaryMin;

    @Column(name = "salary_max")
    private Integer salaryMax;

    @PastOrPresent(message = "Application date cannot be in the future")
    @Column(name = "date_applied", nullable = false)
    private LocalDate dateApplied;

    @Column(name = "source")
    private String source;

    @Column(name = "notes", length = 1000)
    private String notes;

    @Column(name = "status_changed_at", nullable = false)
    private LocalDateTime statusChangedAt;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}