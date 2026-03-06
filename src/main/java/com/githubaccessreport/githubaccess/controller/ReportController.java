package com.githubaccessreport.githubaccess.controller;

import com.githubaccessreport.githubaccess.model.AccessReport;
import com.githubaccessreport.githubaccess.service.GitHubReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/report")
@RequiredArgsConstructor
public class ReportController {

    private final GitHubReportService reportService;

    @GetMapping("/{orgName}")
    public ResponseEntity<?> getAccessReport(@PathVariable String orgName) {
        try {
            AccessReport report = reportService.generateAccessReport(orgName);
            return ResponseEntity.ok(report);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Service is running!");
    }
}