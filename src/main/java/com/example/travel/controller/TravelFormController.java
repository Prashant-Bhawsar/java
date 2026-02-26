
package com.example.travel.controller;

import com.example.travel.dto.UnifiedFormResponse;
import com.example.travel.service.TravelFormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.*;

@RestController
@RequestMapping("/api/forms")
public class TravelFormController {

    @Autowired
    private TravelFormService travelFormService;

    @GetMapping
    public Page<UnifiedFormResponse> getForms(
            @RequestParam(required = false) String travelType,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return travelFormService.getForms(travelType, pageable);
    }
}
