package com.zorvyn_finance.dataprocessing.controller;

import com.zorvyn_finance.dataprocessing.dto.RecordDTO;
import com.zorvyn_finance.dataprocessing.dto.Response;
import com.zorvyn_finance.dataprocessing.service.FinancialRecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/records")
@RequiredArgsConstructor
public class FinancialRecordController {

    private final FinancialRecordService financialService;

    @PreAuthorize("hasAnyRole('ADMIN','ANALYST')")
    @PostMapping("/add")
    public ResponseEntity<?> create(@RequestBody @Valid RecordDTO dto) {
        Response response=financialService.create(dto);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @PreAuthorize("hasAnyRole('ADMIN','ANALYST')")
    @GetMapping("/get-all")
    public ResponseEntity<?> getAll() {
        Response response=financialService.getAllRecords();
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Response response=financialService.deleteRecord(id);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }
}
