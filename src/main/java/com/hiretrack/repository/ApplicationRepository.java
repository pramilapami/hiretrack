package com.hiretrack.repository;

import com.hiretrack.entity.Application;
import com.hiretrack.enums.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.Query;

@Repository
public interface ApplicationRepository extends
    JpaRepository<Application, Long>, JpaSpecificationExecutor<Application>  {
    // Repository methods for Application entity
    boolean existsByCompanyNameIgnoreCaseAndJobTitleIgnoreCaseAndDateApplied(
        String companyName, String jobTitle, LocalDate dateApplied);
    boolean existsByCompanyNameIgnoreCaseAndJobTitleIgnoreCaseAndDateAppliedAndIdNot(
        String companyName, String jobTitle, LocalDate dateApplied, Long id);

    @Query("SELECT a.status, COUNT(a) FROM Application a GROUP BY a.status")
    List<Object[]> countByStatus();

    @Query("SELECT a.workMode, COUNT(a) FROM Application a GROUP BY a.workMode")
    List<Object[]> countByWorkMode();
}