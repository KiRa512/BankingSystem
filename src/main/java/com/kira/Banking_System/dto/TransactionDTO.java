package com.kira.Banking_System.dto;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionDTO {
    private String accountNumber;
    private String transactionType; // "credit" or "debit"
    private BigDecimal amount;
    private String status; // "success" or "failed"
}
