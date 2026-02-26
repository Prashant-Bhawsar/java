
package com.example.travel.dto;

public record UnifiedFormResponse(
        Long formId,
        String travelType,
        String submissionDate,
        String projectCode,
        String vehicleReference
) {}
