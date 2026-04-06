package com.zorvyn_finance.dataprocessing.utils;

import com.zorvyn_finance.dataprocessing.dto.RecordResponseDTO;
import com.zorvyn_finance.dataprocessing.dto.UserDTO;
import com.zorvyn_finance.dataprocessing.entity.FinancialRecord;
import com.zorvyn_finance.dataprocessing.entity.User;

import java.util.List;

public class Utils {
    public static UserDTO userToResponse(User user){
        UserDTO response=new UserDTO();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setActive(user.isActive());
        return response;
    }
    public static List<RecordResponseDTO> getAllRecords(List<FinancialRecord> records){

        return records.stream().map(record -> {
            RecordResponseDTO dto = new RecordResponseDTO();

            dto.setId(record.getId());
            dto.setAmount(record.getAmount());
            dto.setType(record.getType());
            dto.setCategory(record.getCategory());
            dto.setDate(record.getDate());
            dto.setDescription(record.getDescription());

            dto.setUserName(record.getUser().getName());
            dto.setUserEmail(record.getUser().getEmail());

            return dto;
        }).toList();
    }
    public static List<UserDTO> getALlUsers(List<User> users){

        return users.stream().map(record -> {
            UserDTO dto = new UserDTO();

            dto.setId(record.getId());
            dto.setName(record.getName());
            dto.setEmail(record.getEmail());
            dto.setRole(record.getRole());
            dto.setActive(record.isActive());

            return dto;
        }).toList();
    }
}
