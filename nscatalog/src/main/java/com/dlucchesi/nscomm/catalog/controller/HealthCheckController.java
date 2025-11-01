package com.dlucchesi.nscomm.catalog.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

public interface HealthCheckController {
    @GetMapping
    ResponseEntity<String> perform();
}
