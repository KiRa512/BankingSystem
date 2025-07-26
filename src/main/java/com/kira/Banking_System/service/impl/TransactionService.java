package com.kira.Banking_System.service.impl;

import com.kira.Banking_System.dto.TransactionDTO;
import com.kira.Banking_System.entity.Transaction;

import java.math.BigDecimal;
import java.util.List;

public interface TransactionService {
    void saveTransaction(String accountNumber, BigDecimal amount, String transactionType);
    List<TransactionDTO> getBankStatement(String accountNumber, String startDateStr, String endDateStr);
}
