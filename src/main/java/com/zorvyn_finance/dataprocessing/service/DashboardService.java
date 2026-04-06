package com.zorvyn_finance.dataprocessing.service;

import com.zorvyn_finance.dataprocessing.dto.Response;
import com.zorvyn_finance.dataprocessing.enums.RecordType;
import com.zorvyn_finance.dataprocessing.repository.FinancialRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final FinancialRecordRepository recordRepository;

    public Response getSummary() {

        Response response=new Response();
        Double income = recordRepository.sumByType(RecordType.INCOME);
        Double expense = recordRepository.sumByType(RecordType.EXPENSE);

        Map<String, Double> data = new HashMap<>();
        data.put("income", income != null ? income : 0);
        data.put("expense", expense != null ? expense : 0);
        data.put("balance", (income != null ? income : 0) - (expense != null ? expense : 0));

        response.setStatusCode(200);
        response.setMessage("Summary of Records successfully fetched");
        response.setBody(data);
        return response;
    }
}