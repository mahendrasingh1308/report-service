package com.project.report.controller;

import com.project.report.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Controller for Admin Dashboard Report APIs.
 * <p>
 * This controller provides endpoints to fetch various report-related metrics
 * and lists for the Admin Dashboard. All data is fetched from the Content Service
 * via the {@link ReportService}.
 * </p>
 */
@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    // ===== Top Section Metrics =====

    /**
     * Get the total number of reports.
     *
     * @return total count of reports
     */
    @GetMapping("/metrics/total")
    public ResponseEntity<Long> totalReports() {
        return ResponseEntity.ok(reportService.getTotalReports());
    }

    /**
     * Get the number of pending reports.
     *
     * @return count of pending reports
     */
    @GetMapping("/metrics/pending")
    public ResponseEntity<Long> pendingReports() {
        return ResponseEntity.ok(reportService.getPendingReports());
    }

    /**
     * Get the number of reports currently under review.
     *
     * @return count of under-review reports
     */
    @GetMapping("/metrics/under-review")
    public ResponseEntity<Long> underReviewReports() {
        return ResponseEntity.ok(reportService.getUnderReviewReports());
    }

    /**
     * Get the number of resolved reports.
     *
     * @return count of resolved reports
     */
    @GetMapping("/metrics/resolved")
    public ResponseEntity<Long> resolvedReports() {
        return ResponseEntity.ok(reportService.getResolvedReports());
    }

    /**
     * Get the number of disputed reports.
     *
     * @return count of disputed reports
     */
    @GetMapping("/metrics/disputed")
    public ResponseEntity<Long> disputedReports() {
        return ResponseEntity.ok(reportService.getDisputedReports());
    }

    // ===== Reports Table =====

    /**
     * Fetch the list of reports with optional filtering parameters.
     *
     * @param params filter and pagination parameters
     * @return JSON string containing the reports list
     */
    @GetMapping("/list")
    public ResponseEntity<String> getReports(@RequestParam Map<String, String> params) {
        return ResponseEntity.ok(reportService.fetchReportsList(params));
    }

    /**
     * Fetch all top section metrics in a single response.
     * <p>
     * The response contains:
     * <ul>
     *   <li>Total reports</li>
     *   <li>Pending reports</li>
     *   <li>Under-review reports</li>
     *   <li>Resolved reports</li>
     *   <li>Disputed reports</li>
     * </ul>
     * </p>
     *
     * @return map of metrics with their respective counts
     */
    @GetMapping("/metrics")
    public ResponseEntity<Map<String, Long>> metrics() {
        Map<String, Long> metrics = Map.of(
                "total", reportService.getTotalReports(),
                "pending", reportService.getPendingReports(),
                "underReview", reportService.getUnderReviewReports(),
                "resolved", reportService.getResolvedReports(),
                "disputed", reportService.getDisputedReports()
        );
        return ResponseEntity.ok(metrics);
    }
}
