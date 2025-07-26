package com.kira.Banking_System.repository;

import com.kira.Banking_System.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepo extends JpaRepository<Transaction , String> {
    // Additional query methods can be defined here if needed
    // For example, to find transactions by account number or date range
    @Query("SELECT t FROM Transaction t WHERE t.accountNumber = :accountNumber AND t.createdAt BETWEEN :startDate AND :endDate")
    List<Transaction> findByAccountNumberAndDateRange(
            @Param("accountNumber") String accountNumber,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );
}
