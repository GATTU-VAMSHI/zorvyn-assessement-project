package com.zorvyn_finance.dataprocessing.dto;

import com.zorvyn_finance.dataprocessing.enums.RecordType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RecordDTO {

    @NotNull
    private Double amount;

    @NotNull
    private RecordType type;

    @NotBlank
    private String category;
    private String description;
}