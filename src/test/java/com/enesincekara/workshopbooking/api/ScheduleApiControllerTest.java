package com.enesincekara.workshopbooking.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ScheduleApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void returnsConferenceSchedule() throws Exception {
        mockMvc.perform(
                        get("/api/schedule")
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON
                ))
                .andExpect(jsonPath("$.conference")
                        .value("VegaCon 2027"))
                .andExpect(jsonPath("$.sessions").isArray())
                .andExpect(jsonPath("$.sessions.length()").value(3))
                .andExpect(jsonPath("$.sessions[0].title")
                        .value("Building APIs with Spring Boot"))
                .andExpect(jsonPath("$.sessions[0].speaker")
                        .value("Enes Incekara"))
                .andExpect(jsonPath("$.sessions[0].room")
                        .value("Main Hall"))
                .andExpect(jsonPath("$.sessions[0].startsAt")
                        .value("2027-06-09T10:00:00"))
                .andExpect(jsonPath("$.sessions[1].title")
                        .value("Testing Spring Applications"))
                .andExpect(jsonPath("$.sessions[2].title")
                        .value("Java Concurrency in Practice"));
    }
}