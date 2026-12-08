package com.hiretrack.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.hiretrack.repository.ApplicationRepository;
import com.hiretrack.entity.Application;
import com.hiretrack.enums.ApplicationStatus;
import com.hiretrack.enums.WorkMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner seedData(ApplicationRepository applicationRepository) {
        return args -> {
            // Seed initial data for Application entity
            List<Application> applications = List.of(
                new Application("Apple", "Software Engineer", "New York", WorkMode.REMOTE, ApplicationStatus.APPLIED, 105000, 115000, LocalDate.of(2025, 1, 15), "LinkedIn", "Excited about the opportunity!", LocalDateTime.of(2026, 11, 18, 14, 30)),
                new Application("Google", "Data Analyst", "San Francisco", WorkMode.ONSITE, ApplicationStatus.SCREENING, 70000, 80000, LocalDate.of(2025, 2, 10), "Company Website", "Waiting for feedback.", LocalDateTime.of(2026, 12, 1, 4, 30)),
                new Application("Amazon", "Product Manager", "Austin", WorkMode.HYBRID, ApplicationStatus.INTERVIEW, 90000, 100000, LocalDate.of(2025, 3, 5), "Referral", "Interview scheduled for next week.", LocalDateTime.of(2026, 11, 16, 14, 30)),
                new Application("Microsoft", "UX Designer", "Seattle", WorkMode.REMOTE, ApplicationStatus.OFFER, 120000, 130000, LocalDate.of(2026, 4, 20), "Job Board", "Received offer letter.", LocalDateTime.of(2026, 11, 28, 14, 30)),
                new Application("Facebook", "DevOps Engineer", "Boston", WorkMode.ONSITE, ApplicationStatus.REJECTED, 130000, 170000, LocalDate.of(2025, 5, 12), "Company Website", "Thank you for considering my application.", LocalDateTime.of(2026, 10, 4, 14, 30)),
                new Application("Netflix", "QA Engineer", "Chicago", WorkMode.HYBRID, ApplicationStatus.WITHDRAWN, 70000, 80000, LocalDate.of(2025, 6, 18), "Referral", "Withdrew application due to personal reasons.", LocalDateTime.of(2026, 10, 9, 14, 30)),
                new Application("Tesla", "Frontend Developer", "Los Angeles", WorkMode.REMOTE, ApplicationStatus.APPLIED, 150000, 190000, LocalDate.of(2025, 7, 22), "LinkedIn", "Looking forward to the interview.", LocalDateTime.of(2026, 10, 7, 14, 30)),
                new Application("SpaceX", "Backend Developer", "Denver", WorkMode.ONSITE, ApplicationStatus.SCREENING, 85000, 95000, LocalDate.of(2025, 8, 15), "Company Website", "Waiting for the next steps.", LocalDateTime.of(2026, 11, 12, 14, 30)),
                new Application("Airbnb", "Data Scientist", "Miami", WorkMode.HYBRID, ApplicationStatus.INTERVIEW, 95000, 105000, LocalDate.of(2025, 9, 15), "Referral", "Interview went well, awaiting feedback.",LocalDateTime.of(2026, 10, 29, 14, 30)),
                new Application("Uber", "Mobile App Developer", "Portland", WorkMode.REMOTE, ApplicationStatus.OFFER, 95000, 105000, LocalDate.of(2025, 10, 10), "Job Board", "Received offer and negotiating terms.", LocalDateTime.of(2026, 11, 17, 14, 30)),
                new Application("Spotify", "Cloud Engineer", "Atlanta", WorkMode.ONSITE, ApplicationStatus.REJECTED, 85000, 95000, LocalDate.of(2026, 11, 5), "Company Website", "Application was not successful.", LocalDateTime.of(2026, 12, 10, 2, 30)),
                new Application("Dropbox", "Security Analyst", "Dallas", WorkMode.HYBRID, ApplicationStatus.WITHDRAWN, 75000, 85000, LocalDate.of(2025, 6, 2), "Referral", "Withdrew application due to other commitments.", LocalDateTime.of(2026, 9, 5, 14, 30)),
                new Application("Slack", "AI Researcher", "San Diego", WorkMode.REMOTE, ApplicationStatus.APPLIED, 125000, 135000, LocalDate.of(2025, 1, 10), "LinkedIn", "Excited about the AI research role.", LocalDateTime.of(2026, 8, 8, 14, 30)),
                new Application("Comcast", "Blockchain Developer", "Austin", WorkMode.ONSITE, ApplicationStatus.SCREENING, 90000, 100000, LocalDate.of(2025, 2, 5), "Company Website", "Waiting for the screening results.", LocalDateTime.of(2026, 12, 6, 14, 30)),
                new Application("Wayfair", "Robotics Engineer", "Boston", WorkMode.REMOTE, ApplicationStatus.OFFER, 95000, 105000, LocalDate.of(2025, 4, 25), "Job Board", "Received offer and reviewing the terms.", LocalDateTime.of(2026, 11, 2, 14, 30)),
                new Application("GMC", "Network Engineer", "Seattle", WorkMode.ONSITE, ApplicationStatus.REJECTED, 80000, 90000, LocalDate.of(2026, 5, 30), "Company Website", "Application was not successful.", LocalDateTime.of(2026, 10, 10, 14, 30)),
                new Application("Ford", "Embedded Systems Engineer", "Detroit", WorkMode.HYBRID, ApplicationStatus.WITHDRAWN, 105000, 115000, LocalDate.of(2026, 6, 15), "Referral", "Withdrew application due to personal reasons.", LocalDateTime.of(2026, 12, 8, 14, 30))
            );
            applicationRepository.saveAll(applications);
            // Add more sample applications as needed
        };
    }
}