package com.kira.Banking_System.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String transactionId;
    private String accountNumber;
    private String transactionType; // "credit" or "debit"
    private BigDecimal amount;
    private String status; // "success" or "failed"
    @CreationTimestamp
    private LocalDate createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

}
