package com.enesincekara.workshopbooking.api;

import java.util.List;

public record Schedule(
        String conference,
        List<Session> sessions
) {
}
