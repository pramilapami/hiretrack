package com.hiretrack.service;

import com.hiretrack.dto.ApplicationResponse;
import com.hiretrack.dto.ApplicationRequest;
import com.hiretrack.dto.StatusUpdateRequest;
import com.hiretrack.dto.ApplicationFollowup;
import com.hiretrack.dto.ApplicationStatsResponse;
import com.hiretrack.entity.Application;
import com.hiretrack.repository.ApplicationRepository;
import com.hiretrack.repository.ApplicationSpecification;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.hiretrack.enums.ApplicationStatus;
import com.hiretrack.enums.WorkMode;
import com.hiretrack.exception.ApplicationNotFoundException;
import com.hiretrack.exception.DuplicateApplicationException;
import com.hiretrack.exception.InvalidStatusTransitionException;
import com.hiretrack.exception.InvalidSalaryRangeException;
import com.hiretrack.exception.InvalidRangeException;
import org.springframework.data.jpa.domain.Specification;
import com.hiretrack.dto.ApplicationFilter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.EnumMap;
import java.util.Map;
import jakarta.transaction.Transactional;
import java.time.Clock;
import java.time.LocalDateTime;

@Service
public class ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final Clock clock;

    public ApplicationService(ApplicationRepository applicationRepository, Clock clock) {
        this.applicationRepository = applicationRepository;
        this.clock = clock;
    }

    public List<ApplicationResponse> getAllApplications() {
        List<Application> applications = applicationRepository.findAll();
        return applications.stream()
                .map(ApplicationResponse::fromEntity)
                .collect(Collectors.toList());
    }
    private Application findOrThrow(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> new ApplicationNotFoundException(id));
    }
    public ApplicationResponse getApplicationById(Long id) {
        return ApplicationResponse.fromEntity(findOrThrow(id));
    }
    private void checkDuplicate(ApplicationRequest request) {
        if(applicationRepository.existsByCompanyNameIgnoreCaseAndJobTitleIgnoreCaseAndDateApplied(
            request.companyName().trim(), request.jobTitle().trim(), request.dateApplied())){
            throw new DuplicateApplicationException(request.companyName(), request.jobTitle(), request.dateApplied());
        }
    }
    private void validateSalaryRange(Integer min, Integer max) {
        if (min != null && max != null && min > max) {
            throw new InvalidSalaryRangeException(min, max);   // → 400 in the advice
        }
    }
    public ApplicationResponse createApplication(ApplicationRequest request) {
        checkDuplicate(request);
        validateSalaryRange(request.salaryMin(), request.salaryMax());
        Application app = request.toEntity();
        app.setStatusChangedAt(LocalDateTime.now(clock));

        return ApplicationResponse.fromEntity(applicationRepository.save(app));
    }
    public ApplicationResponse updateApplication(Long id, ApplicationRequest request) {
        Application existing = findOrThrow(id);
        if (applicationRepository.existsByCompanyNameIgnoreCaseAndJobTitleIgnoreCaseAndDateAppliedAndIdNot(
                request.companyName().trim(), request.jobTitle().trim(), request.dateApplied(), id)){
            throw new DuplicateApplicationException(request.companyName().trim(), request.jobTitle().trim(), request.dateApplied());
        }
        validateSalaryRange(request.salaryMin(), request.salaryMax());
        request.applyTo(existing);
        return ApplicationResponse.fromEntity(applicationRepository.save(existing));
    }
    public ApplicationResponse updateStatus(Long id, StatusUpdateRequest req){
        Application existing = findOrThrow(id);
        if (!existing.getStatus().canMoveTo(req.status()))
            throw new InvalidStatusTransitionException(existing.getStatus(), req.status());
        existing.setStatus(req.status());
        existing.setStatusChangedAt(LocalDateTime.now(clock));
        Application updatedApplication = applicationRepository.save(existing);
        return ApplicationResponse.fromEntity(updatedApplication);
    }

    @Transactional
    public void deleteApplication(Long id){
        Application existing = findOrThrow(id);
        applicationRepository.delete(existing);
    }
    public List<ApplicationResponse> getFilteredApplications(String searchBy){
        Specification<Application> spec = Specification
            .allOf(ApplicationSpecification.matchesSearchText(searchBy));
        return applicationRepository.findAll(spec)
            .stream()
            .map(ApplicationResponse::fromEntity)
            .toList();
    }
    private Specification<Application> toSpec(ApplicationFilter f) {
        return Specification.allOf(
            ApplicationSpecification.hasStatusIn(f.status()),
            ApplicationSpecification.hasWorkMode(f.workMode()),
            ApplicationSpecification.companyContains(f.companyName()),
            ApplicationSpecification.appliedBetween(f.startDate(), f.endDate()),
            ApplicationSpecification.salaryAtLeast(f.minSalary())
        );
    }
    public Page<ApplicationResponse> listApplications(ApplicationFilter f, Pageable pageable) {
        return applicationRepository.findAll(
            Specification.allOf(
                ApplicationSpecification.hasStatusIn(f.status()),
                ApplicationSpecification.hasWorkMode(f.workMode()),
                ApplicationSpecification.companyContains(f.companyName()),
                ApplicationSpecification.appliedBetween(f.startDate(), f.endDate()),
                ApplicationSpecification.salaryAtLeast(f.minSalary())
            ), pageable
        ).map(ApplicationResponse::fromEntity);
    }
    public Page<ApplicationFollowup> getFollowUps(Integer days, Pageable pageable){
        LocalDateTime today = LocalDateTime.now(clock);
        LocalDateTime cutoff = today.minusDays(days);
        if (days < 1 || days > 365)
            throw new InvalidRangeException(days);

        return applicationRepository.findAll(Specification.allOf(
            ApplicationSpecification.hasStatusIn(ApplicationStatus.AWAITING_RESPONSE),
            ApplicationSpecification.statusChangedBefore(cutoff)
        ), pageable).map(app -> ApplicationFollowup.fromEntity(app, today));
    }

    public ApplicationStatsResponse getStats() {
        Map<ApplicationStatus, Long> byStatus = new EnumMap<>(ApplicationStatus.class);
        for (ApplicationStatus s : ApplicationStatus.values()) byStatus.put(s, 0L);
        for (Object[] row : applicationRepository.countByStatus())
            byStatus.put((ApplicationStatus) row[0], (Long) row[1]);

        Map<WorkMode, Long> byWorkMode = new EnumMap<>(WorkMode.class);
        for (WorkMode s : WorkMode.values()) byWorkMode.put(s, 0L);
        for (Object[] row : applicationRepository.countByWorkMode())
            byWorkMode.put((WorkMode) row[0], (Long) row[1]);

        long total = byStatus.values().stream().mapToLong(Long::longValue).sum();
        double rate = total == 0 ? 0.0 : Math.round((total - byStatus.get(ApplicationStatus.APPLIED)) * 1000.0 / total) / 10.0;

        return new ApplicationStatsResponse(total, byStatus, byWorkMode, rate);
    }
}