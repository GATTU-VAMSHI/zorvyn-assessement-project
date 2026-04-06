package com.zorvyn_finance.dataprocessing.service;

import com.zorvyn_finance.dataprocessing.dto.RecordDTO;
import com.zorvyn_finance.dataprocessing.dto.RecordResponseDTO;
import com.zorvyn_finance.dataprocessing.dto.Response;
import com.zorvyn_finance.dataprocessing.entity.FinancialRecord;
import com.zorvyn_finance.dataprocessing.entity.User;
import com.zorvyn_finance.dataprocessing.exception.CustomException;
import com.zorvyn_finance.dataprocessing.repository.FinancialRecordRepository;
import com.zorvyn_finance.dataprocessing.repository.UserRepository;
import com.zorvyn_finance.dataprocessing.security.JWTokenProvider;
import com.zorvyn_finance.dataprocessing.utils.Utils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FinancialRecordService {

    private final FinancialRecordRepository recordRepo;
    private final UserRepository userRepo;
    private final JWTokenProvider jwTokenProvider;

    public Response create(RecordDTO dto) {
        Response response=new Response();
        try {
            User user=jwTokenProvider.getCurrentUser();
            FinancialRecord record = new FinancialRecord();
            record.setAmount(dto.getAmount());
            record.setType(dto.getType());
            record.setCategory(dto.getCategory());
            record.setDescription(dto.getDescription());
            record.setDate(LocalDate.now());
            record.setUser(user);
            recordRepo.save(record);
            response.setStatusCode(201);
            response.setMessage("Record created Successfully");
        } catch (CustomException e) {
            response.setStatusCode(400);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error occured while creating record "+e.getMessage());
        }
        return response;
    }

    public Response getAllRecords() {
        Response response=new Response();
        response.setStatusCode(200);
        response.setMessage("Successfully fetched records");
        List<RecordResponseDTO> responseBody= Utils.getAllRecords(recordRepo.findAll());
        response.setBody(responseBody);
        return response;
    }

    public Response deleteRecord(Long id) {
        Response response=new Response();
        try{
            recordRepo.findById(id).orElseThrow(() -> new CustomException("Record not found"));
            recordRepo.deleteById(id);
            response.setStatusCode(204);
            response.setMessage("Successfully deleted record");
        } catch (CustomException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error occured while deleting record "+e.getMessage());
        }
        return response;
    }
}