package com.enesincekara.workshopbooking.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
public class ScheduleApiController {

    @GetMapping("/api/schedule")
    public Schedule schedule(){
        Session session = new Session(
                "Building APIs with Spring Boot",
                "Enes Incekara",
                "Main Hall",
                LocalDateTime.of(2027,6,9,10,0)
        );

        Session testingSession = new Session(
                "Testing Spring Applications",
                "Alex Morgan",
                "Room A",
                LocalDateTime.of(2027,6,9,11,0)
        );
        Session concurrencySession = new Session(
                "Java Concurrency in Practice",
                "Sam Taylor",
                "Main Hall",
                LocalDateTime.of(2027,6,9,12,0)
        );


        return new Schedule(
                "VegaCon 2027",
                List.of(session, testingSession, concurrencySession)
        );

    }
}
