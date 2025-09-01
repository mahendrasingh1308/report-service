package com.project.report.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for holding top-section metrics counts (for dashboard).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MetricsResponse {

    private long totalReports;
    private long pendingReports;
    private long underReviewReports;
    private long resolvedReports;
    private long disputedReports;
}
