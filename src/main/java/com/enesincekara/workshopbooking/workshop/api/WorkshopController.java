package com.enesincekara.workshopbooking.workshop.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api/workshops")
public class WorkshopController {

    @GetMapping
    public List<WorkshopSummary> listWorkshops() {
        WorkshopSummary workshop = new WorkshopSummary(
                1L,
                "PostgreSQL Query Plans",
                12,
                0

        );

        return List.of(workshop);
    }
}
