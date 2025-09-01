package com.project.report.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO for holding individual report data fetched from content-service.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportResponse {

    private String reportId;
    private String reporterName;
    private String reportedCreatorName;
    private String postId;
    private String reason;
    private LocalDate reportedAt;
    private String status;
}
