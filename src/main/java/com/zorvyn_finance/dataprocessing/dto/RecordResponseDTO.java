package com.zorvyn_finance.dataprocessing.dto;

import com.zorvyn_finance.dataprocessing.enums.RecordType;
import lombok.Data;

import java.time.LocalDate;

@Data
public class RecordResponseDTO {
    private Long id;
    private Double amount;
    private RecordType type;
    private String category;
    private LocalDate date;
    private String description;
    private String userName;
    private String userEmail;
}
