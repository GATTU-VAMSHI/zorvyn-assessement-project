package com.zorvyn_finance.dataprocessing.dto;

import com.zorvyn_finance.dataprocessing.enums.Role;
import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String name;
    private String email;
    private Role role;
    private boolean active;
}
