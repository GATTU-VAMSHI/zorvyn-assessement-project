package com.zorvyn_finance.dataprocessing.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.zorvyn_finance.dataprocessing.enums.Role;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Response {
    private String token;
    private Role role;
    private int statusCode;
    private String message;
    private Object body;
}
