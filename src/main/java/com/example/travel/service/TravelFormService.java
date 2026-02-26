
package com.example.travel.service;

import com.example.travel.dto.UnifiedFormResponse;
import com.example.travel.entity.FormCommon;
import com.example.travel.repository.FormCommonRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;

@Service
public class TravelFormService {

    private final FormCommonRepository repository;
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public TravelFormService(FormCommonRepository repository) {
        this.repository = repository;
    }

    public Page<UnifiedFormResponse> getForms(String type, Pageable pageable) {
        Page<FormCommon> page = (type == null)
                ? repository.findAllByOrderBySubmissionDateDesc(pageable)
                : repository.findByTypeOrderBySubmissionDateDesc(type, pageable);

        return page.map(formCommon -> new UnifiedFormResponse(
                formCommon.getId(),
                formCommon.getType(),
                formCommon.getSubmissionDate().format(DATE_TIME_FORMATTER),
                formCommon.getFlightDetails() != null ? formCommon.getFlightDetails().getProjectACode()
                        : formCommon.getTrainDetails().getProjectBCode(),
                formCommon.getFlightDetails() != null ? formCommon.getFlightDetails().getFlightNumber()
                        : formCommon.getTrainDetails().getTrainPnr()
        ));
    }
}
