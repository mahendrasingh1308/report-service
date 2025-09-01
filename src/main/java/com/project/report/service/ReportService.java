package com.project.report.service;

import java.util.Map;

/**
 * Service interface for handling report-related operations.
 * <p>
 * This interface defines the contract for fetching report statistics
 * and retrieving report lists from the Content Service.
 * </p>
 */
public interface ReportService {

    /**
     * Get the total number of reports in the system.
     *
     * @return total report count
     */
    long getTotalReports();

    /**
     * Get the number of reports with {@code PENDING} status.
     *
     * @return pending report count
     */
    long getPendingReports();

    /**
     * Get the number of reports with {@code UNDER_REVIEW} status.
     *
     * @return under-review report count
     */
    long getUnderReviewReports();

    /**
     * Get the number of reports with {@code RESOLVED} status.
     *
     * @return resolved report count
     */
    long getResolvedReports();

    /**
     * Get the number of reports with {@code DISPUTED} status.
     *
     * @return disputed report count
     */
    long getDisputedReports();

    /**
     * Fetch a list of reports from Content Service based on filter parameters.
     *
     * @param params query parameters as key-value pairs
     * @return JSON string containing report list
     */
    String fetchReportsList(Map<String, String> params);
}
