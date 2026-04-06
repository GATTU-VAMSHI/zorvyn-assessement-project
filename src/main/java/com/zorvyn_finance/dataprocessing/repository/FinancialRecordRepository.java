package com.zorvyn_finance.dataprocessing.repository;

import com.zorvyn_finance.dataprocessing.entity.FinancialRecord;
import com.zorvyn_finance.dataprocessing.enums.RecordType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord,Long> {

    Optional<FinancialRecord> findById(Long Id);

    @Query("SELECT SUM(f.amount) FROM FinancialRecord f WHERE f.type = :type")
    Double sumByType(@Param("type") RecordType type);
}
