package com.zorvyn_finance.dataprocessing.controller;

import com.zorvyn_finance.dataprocessing.dto.Response;
import com.zorvyn_finance.dataprocessing.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/summary")
    public ResponseEntity<?> summary() {
        Response response=dashboardService.getSummary();
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }
}
