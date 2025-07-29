package com.kira.Banking_System.controllers;

import com.kira.Banking_System.dto.*;
import com.kira.Banking_System.entity.Transaction;
import com.kira.Banking_System.entity.User;
import com.kira.Banking_System.service.impl.TransactionService;
import com.kira.Banking_System.service.impl.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;
    private final TransactionService transactionService;

    public UserController(UserService userService , TransactionService transactionService) {
        this.userService = userService;
        this.transactionService = transactionService;
    }

    @PostMapping
    public BankResponse createAccount(@RequestBody UserRequest userRequest){
        return userService.createUser(userRequest);
    }

    @PostMapping("login")
    public String login(@RequestBody LogInDTO logInUser) {
        return userService.login(logInUser);
    }


    @GetMapping("emailEnquiry")
    public BankResponse getAccountByEmail(@RequestBody String email) {
        return userService.getUserByEmail(email);
    }

    @GetMapping("nameEnquiry")
    public BankResponse balanceEnquiry(@RequestBody EnquiryRequest accountNumber) {
        return userService.BalanceEnquiry(accountNumber);
    }

    @GetMapping("creditAccount")
    public BankResponse creditAccount(@RequestBody CreditDebitRequest creditDebitRequest) {
        return userService.creditAccount(creditDebitRequest);
    }

    @GetMapping("debitAccount")
    public BankResponse debitAccount(@RequestBody CreditDebitRequest creditDebitRequest) {
        return userService.debitAccount(creditDebitRequest);
    }

    @PostMapping("transfer")
    public BankResponse transfer(@RequestBody TransferRequest transferRequest) {
        return userService.transfer(transferRequest);
    }

    @GetMapping("transactionHistory")
    public List<TransactionDTO> transactionHistory(@RequestParam String accountNumber ,
                                                @RequestParam String startDateStr,
                                                @RequestParam String endDateStr)  {
        return transactionService.getBankStatement(accountNumber , startDateStr, endDateStr);
    }
}
