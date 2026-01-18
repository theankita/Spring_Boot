package com.edutrack.EduTrackRecordsPortal.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheck
{
    @GetMapping("Check")
    public String HealthStatus()
    {
        return "Portal is live";
    }
}