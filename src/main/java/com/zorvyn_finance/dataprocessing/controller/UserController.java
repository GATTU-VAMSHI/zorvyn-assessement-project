package com.zorvyn_finance.dataprocessing.controller;

import com.zorvyn_finance.dataprocessing.dto.CreateUser;
import com.zorvyn_finance.dataprocessing.dto.Response;
import com.zorvyn_finance.dataprocessing.dto.UserDTO;
import com.zorvyn_finance.dataprocessing.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@AllArgsConstructor
public class UserController {
    private final UserService userService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("create")
    public ResponseEntity<?> create(@RequestBody @Valid CreateUser user) {
        Response response=userService.createUserByAdmin(user);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @PreAuthorize("hasAnyRole('ADMIN','ANALYST')")
    @GetMapping("/get-all-users")
    public ResponseEntity<?> getAll() {
        Response response=userService.getAllUsers();
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @PreAuthorize("hasAnyRole('ADMIN','ANALYST')")
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Response response=userService.getUserById(id);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,
                                    @RequestBody UserDTO dto) {
        Response response=userService.updateUser(id,dto);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Response response=userService.deleteUser(id);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{id}/toggle-status")
    public ResponseEntity<?> toggle(@PathVariable Long id) {
        Response response=userService.toggleStatus(id);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }
}
