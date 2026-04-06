package com.zorvyn_finance.dataprocessing.service;

import com.zorvyn_finance.dataprocessing.dto.*;
import com.zorvyn_finance.dataprocessing.entity.User;
import com.zorvyn_finance.dataprocessing.enums.Role;
import com.zorvyn_finance.dataprocessing.exception.CustomException;
import com.zorvyn_finance.dataprocessing.repository.UserRepository;
import com.zorvyn_finance.dataprocessing.security.JWTokenProvider;
import com.zorvyn_finance.dataprocessing.utils.Utils;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserService {
    private UserRepository userRepository;

    private PasswordEncoder passwordEncoder;
    private AuthenticationManager authenticationManager;
    private JWTokenProvider jwTokenProvider;


    public Response registerAdmin(RegisterUser newuser){
        Response response=new Response();
        try{
            if (userRepository.existsByEmail(newuser.getEmail())){
                throw new CustomException(newuser.getEmail()+"Email already exists");
            }
            if (newuser.getRole() == null || newuser.getRole()!=Role.ADMIN ) {
                newuser.setRole(Role.ADMIN);
            }
            User user =new User();
            user.setName(newuser.getName());
            user.setEmail(newuser.getEmail());
            user.setPassword(passwordEncoder.encode(newuser.getPassword()));
            user.setRole(newuser.getRole());
            user.setActive(true);
            User savedUser=userRepository.save(user);
            response.setStatusCode(200);
            response.setMessage("Admin User created successfully");
            response.setBody(Utils.userToResponse(savedUser));
        } catch (CustomException e) {
            response.setStatusCode(400);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error Occurred During USer Registration "+e.getMessage());
        }
        return response;
    }

    public Response register(RegisterUser newuser){
        Response response=new Response();
        try{
            if (userRepository.existsByEmail(newuser.getEmail())){
                throw new CustomException(newuser.getEmail()+" Email already exists");
            }
            if(newuser.getRole()==Role.ADMIN){
                throw new CustomException("You cannot create an Admin account");
            }
            if (newuser.getRole() == null ) {
                newuser.setRole(Role.VIEWER);
            }
            User user =new User();
            user.setName(newuser.getName());
            user.setEmail(newuser.getEmail());
            user.setPassword(passwordEncoder.encode(newuser.getPassword()));
            user.setRole(newuser.getRole());
            user.setActive(true);
            User savedUser=userRepository.save(user);
            response.setStatusCode(200);
            response.setMessage("User created successfully");
            response.setBody(Utils.userToResponse(savedUser));

        } catch (CustomException e) {
            response.setStatusCode(400);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error Occurred During USer Registration "+e.getMessage());
        }
        return response;
    }

    public Response createUserByAdmin(@Valid CreateUser newuser) {
        Response response=new Response();
        try{
            if (userRepository.existsByEmail(newuser.getEmail())){
                throw new CustomException(newuser.getEmail()+" Email already exists");
            }

            if (newuser.getRole() == null ) {
                newuser.setRole(Role.VIEWER);
            }
            if(newuser.getPassword()==null || newuser.getPassword().isEmpty()){
                newuser.setPassword("USER123");
            }
            User user =new User();
            user.setName(newuser.getName());
            user.setEmail(newuser.getEmail());
            user.setPassword(passwordEncoder.encode(newuser.getPassword()));
            user.setRole(newuser.getRole());
            user.setActive(true);
            User savedUser=userRepository.save(user);
            response.setStatusCode(200);
            response.setMessage("User created successfully");
            response.setBody(Utils.userToResponse(savedUser));

        } catch (CustomException e) {
            response.setStatusCode(400);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error Occurred During USer Registration "+e.getMessage());
        }
        return response;
    }

    public Response login(LoginUser user) {
        Response response = new Response();

        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword()));
            var responseUser = userRepository.findByEmail(user.getEmail()).orElseThrow(() -> new CustomException("user Not found"));

            var token = jwTokenProvider.generateToken(responseUser);
            response.setBody(Utils.userToResponse(responseUser));
            response.setStatusCode(200);
            response.setToken(token);
            response.setRole(responseUser.getRole());
            response.setMessage("Login successful");

        } catch (CustomException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());

        } catch (Exception e) {

            response.setStatusCode(500);
            response.setMessage("Error Occurred During user login " + e.getMessage());
        }
        return response;
    }
    public Response getAllUsers() {
        Response response = new Response();
        response.setStatusCode(200);
        response.setMessage("Successfully fetched all users");
        List<UserDTO> bodyResponse=Utils.getALlUsers(userRepository.findAll());
        response.setBody(bodyResponse);
        return response;
    }

    public Response getUserById(Long id) {
        Response response = new Response();
        try {
           User user= userRepository.findById(id).orElseThrow(()->new CustomException("user with id "+id+" Not found"));
           response.setStatusCode(200);
           response.setMessage("User fetched Success");
           response.setBody(Utils.userToResponse(user));
        } catch (CustomException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error Occurred During fetching user " + e.getMessage());
        }
        return response;
    }

    public Response updateUser(Long id, UserDTO dto) {
        Response response = new Response();
        try{

            User user = userRepository.findById(id).orElseThrow(() -> new CustomException("user with id "+id+" Not found"));
            user.setName(dto.getName());
            user.setEmail(dto.getEmail());
            if (dto.getRole() != null) {
                user.setRole(dto.getRole());
            }
            User userRes=userRepository.save(user);
            response.setStatusCode(200);
            response.setMessage("User Updated successfully");
            response.setBody(Utils.userToResponse(userRes));
        } catch (CustomException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());

        } catch (Exception e) {

            response.setStatusCode(500);
            response.setMessage("Error Occurred During updating user " + e.getMessage());
        }
        return response;

    }

    public Response deleteUser(Long id) {
        Response response=new Response();
        try{
            userRepository.findById(id).orElseThrow(() -> new CustomException("User not found with id "+id));
            userRepository.deleteById(id);
            response.setStatusCode(204);
            response.setMessage("Successfully deleted record");
        } catch (CustomException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error occured while deleting user "+e.getMessage());
        }
        return response;
    }

    public Response toggleStatus(Long id) {
        Response response=new Response();
        try{
            User user = userRepository.findById(id).orElseThrow(()->new CustomException("User not found with id "+id));
            user.setActive(!user.isActive());
            User savedUser=userRepository.save(user);
            response.setStatusCode(200);
            response.setMessage("status changed successfully");
            response.setBody(Utils.userToResponse(savedUser));
        } catch (CustomException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error occured while changing active status "+e.getMessage());
        }
        return response;

    }



}
