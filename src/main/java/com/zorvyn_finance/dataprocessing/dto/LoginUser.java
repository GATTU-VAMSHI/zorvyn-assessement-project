package com.zorvyn_finance.dataprocessing.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginUser {
    @NotBlank(message = "Email is must to login")
    private String email;
    @NotBlank(message = "Password is must to login")
    private String password;
}
