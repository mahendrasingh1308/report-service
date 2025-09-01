package com.project.report.service.impl;

import com.project.report.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;
import java.util.StringJoiner;

/**
 * Implementation of {@link ReportService} that interacts with the Content Service
 * via REST APIs to retrieve report data and counts by their status.
 * <p>
 * This service acts as a client layer to the Content Service and
 * delegates reporting-related queries such as total reports,
 * pending reports, under review reports, resolved reports, and disputed reports.
 * </p>
 */
@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    /**
     * REST client used to perform HTTP calls to the Content Service.
     */
    private final RestTemplate restTemplate;

    /**
     * Base URL of the Content Service, injected from application properties.
     * <p>
     * Example: {@code http://localhost:8082/api/content/reports}
     * </p>
     */
    @Value("${content.service.url}")
    private String contentServiceUrl;

    /**
     * Fetches the total count of all reports from the Content Service.
     *
     * @return total number of reports
     */
    @Override
    public long getTotalReports() {
        return restTemplate.getForObject(contentServiceUrl + "/count/total", Long.class);
    }

    /**
     * Fetches the total number of pending reports from the Content Service.
     *
     * @return total number of pending reports
     */
    @Override
    public long getPendingReports() {
        return restTemplate.getForObject(contentServiceUrl + "/count?status=PENDING", Long.class);
    }

    /**
     * Fetches the total number of under review reports from the Content Service.
     *
     * @return total number of under review reports
     */
    @Override
    public long getUnderReviewReports() {
        return restTemplate.getForObject(contentServiceUrl + "/count?status=UNDER_REVIEW", Long.class);
    }

    /**
     * Fetches the total number of resolved reports from the Content Service.
     *
     * @return total number of resolved reports
     */
    @Override
    public long getResolvedReports() {
        return restTemplate.getForObject(contentServiceUrl + "/count?status=RESOLVED", Long.class);
    }

    /**
     * Fetches the total number of disputed reports from the Content Service.
     *
     * @return total number of disputed reports
     */
    @Override
    public long getDisputedReports() {
        return restTemplate.getForObject(contentServiceUrl + "/count?status=DISPUTED", Long.class);
    }

    /**
     * Fetches a list of reports from the Content Service with optional query parameters.
     *
     * @param params map of query parameters (e.g., status, page, size)
     * @return JSON response as a String containing reports
     */
    @Override
    public String fetchReportsList(Map<String, String> params) {
        String url = contentServiceUrl + buildQuery(params);
        return restTemplate.getForObject(url, String.class);
    }

    /**
     * Builds a query string from the provided parameters.
     *
     * @param params map of query parameters
     * @return query string (e.g., {@code ?status=PENDING&page=1})
     */
    private String buildQuery(Map<String, String> params) {
        if (params == null || params.isEmpty()) return "";
        StringJoiner joiner = new StringJoiner("&", "?", "");
        params.forEach((k, v) -> joiner.add(k + "=" + v));
        return joiner.toString();
    }
}
