package com.zorvyn_finance.dataprocessing.controller;


import com.zorvyn_finance.dataprocessing.dto.RegisterUser;
import com.zorvyn_finance.dataprocessing.dto.LoginUser;
import com.zorvyn_finance.dataprocessing.dto.Response;
import com.zorvyn_finance.dataprocessing.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {
    private UserService userService;

    @PostMapping("/register/user/admin")
    public ResponseEntity<?> registerAdmin(@RequestBody @Valid RegisterUser user){
        Response res=userService.registerAdmin(user);
        return ResponseEntity.status(res.getStatusCode()).body(res);
    }
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody @Valid RegisterUser user){
        Response res=userService.register(user);
        return ResponseEntity.status(res.getStatusCode()).body(res);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody @Valid LoginUser user){
        Response res=userService.login(user);
        return ResponseEntity.status(res.getStatusCode()).body(res);
    }
}
