package com.kira.Banking_System.service.impl;

import com.kira.Banking_System.dto.TransactionDTO;
import com.kira.Banking_System.entity.Transaction;
import com.kira.Banking_System.repository.TransactionRepo;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService{
    private final TransactionRepo transactionRepo;

    public TransactionServiceImpl(TransactionRepo transactionRepo) {
        this.transactionRepo = transactionRepo;
    }
    private TransactionDTO buildTransactionDTO(String accountNumber, BigDecimal amount, String transactionType) {
        return TransactionDTO.builder()
                .accountNumber(accountNumber)
                .amount(amount)
                .transactionType(transactionType)
                .status("SUCCESS")
                .build();
    }

    @Override
    public void saveTransaction(String accountNumber, BigDecimal amount, String transactionType) {

        TransactionDTO transactionDTO = buildTransactionDTO(accountNumber, amount, transactionType);
        Transaction transaction =  Transaction.builder()
                .accountNumber(transactionDTO.getAccountNumber())
                .amount(transactionDTO.getAmount())
                .transactionType(transactionDTO.getTransactionType())
                .status(transactionDTO.getStatus())
                .build();

        transactionRepo.save(transaction);
        System.out.println("Transaction saved successfully: " );
    }
    @Override
    public List<TransactionDTO> getBankStatement(String accountNumber, String startDateStr, String endDateStr) {
        // This method should interact with the repository to fetch transactions
        // for the given account number and return them as a list.
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate startDate = LocalDate.parse(startDateStr , dateFormatter);
        LocalDate endDate = LocalDate.parse(endDateStr , dateFormatter);
        List<Transaction> transactions = transactionRepo.findByAccountNumberAndDateRange(accountNumber, startDate, endDate);
        return transactions.stream().map(this::convertToDTO).toList();
    }

    private TransactionDTO convertToDTO(Transaction transaction){
        return TransactionDTO.builder()
                .transactionType(transaction.getTransactionType())
                .accountNumber(transaction.getAccountNumber())
                .amount(transaction.getAmount())
                .status(transaction.getStatus())
                .build();
    }
}
