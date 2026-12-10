package com.hiretrack.controller;

import com.hiretrack.dto.ApplicationResponse;
import com.hiretrack.dto.ApplicationRequest;
import com.hiretrack.dto.StatusUpdateRequest;
import com.hiretrack.dto.ApplicationFollowup;
import com.hiretrack.dto.ApplicationStatsResponse;
import com.hiretrack.service.ApplicationService;
import com.hiretrack.entity.Application;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseStatus;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import com.hiretrack.enums.ApplicationStatus;
import com.hiretrack.enums.WorkMode;
import com.hiretrack.dto.ApplicationFilter;
import java.time.LocalDate;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import static org.springframework.data.domain.Sort.Direction.ASC;
import static org.springframework.data.domain.Sort.Direction.DESC;
import static org.springframework.format.annotation.DateTimeFormat.ISO.DATE;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }
    @GetMapping("/search")
    public List<ApplicationResponse> getAllApplicationsBySearchText(@RequestParam(required = false) String q){
        return applicationService.getFilteredApplications(q);
    }
    @GetMapping
    public Page<ApplicationResponse> list(
        @RequestParam(required = false) List<ApplicationStatus> status,
        @RequestParam(required = false) WorkMode workMode,
        @RequestParam(required = false) String companyName,
        @RequestParam(required = false) @DateTimeFormat(iso = DATE) LocalDate startDate,
        @RequestParam(required = false) @DateTimeFormat(iso = DATE) LocalDate endDate,
        @RequestParam(required = false) Integer minSalary,
        @PageableDefault(size = 10, sort = "dateApplied", direction = DESC) Pageable pageable
    ) {
        return applicationService.listApplications(new ApplicationFilter(status, workMode, companyName, startDate, endDate, minSalary, null), pageable);
    }
    @GetMapping("/follow-ups")
    public Page<ApplicationFollowup> followUps(
        @RequestParam(defaultValue = "7") @Min(1) @Max(365) Integer days,
        @PageableDefault(size = 10, sort = "statusChangedAt", direction = ASC) Pageable pageable
    ) {
        return applicationService.getFollowUps(days, pageable);
    }
    // @GetMapping("/{id}/history")
    // public Page<ApplicationHistory> getApplicationHistory(
    //     @PathVariable Long id,
    //     @PageableDefault(size = 10, sort = "statusChangedAt", direction = ASC) Pageable pageable
    // ) {
    //     return applicationService.getFollowUps(1, pageable);
    // }
    @GetMapping("/stats")
    public ApplicationStatsResponse getStats(){
        return applicationService.getStats();
    }
    @GetMapping("/{id}")
    public ApplicationResponse getApplicationById(@PathVariable Long id) {
        return applicationService.getApplicationById(id);
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApplicationResponse createApplication(@Valid @RequestBody ApplicationRequest applicationRequest) {
        return applicationService.createApplication(applicationRequest);
    }
    @PutMapping("/{id}")
    public ApplicationResponse updateApplication(@PathVariable Long id, @Valid @RequestBody ApplicationRequest applicationRequest){
        return applicationService.updateApplication(id, applicationRequest);
    }

    @PatchMapping("/{id}/status")
    public ApplicationResponse patchApplication(@PathVariable Long id, @Valid @RequestBody StatusUpdateRequest statusPayload){
        return applicationService.updateStatus(id, statusPayload);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteApplication(@PathVariable Long id){
        applicationService.deleteApplication(id);
    }
}