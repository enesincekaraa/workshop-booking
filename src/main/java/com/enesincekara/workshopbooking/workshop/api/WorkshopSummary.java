package com.enesincekara.workshopbooking.workshop.api;

public record WorkshopSummary(
        long id,
        String title,
        int capacity,
        int remainingSeats
) {
}
