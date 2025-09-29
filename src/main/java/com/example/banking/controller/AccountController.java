package com.example.banking.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import com.example.banking.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.math.BigDecimal;
import lombok.*;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PreAuthorize("hasAnyRole('CUSTOMER','MANAGER')")
    @GetMapping("/{accountId}/balance")
    public ResponseEntity<BigDecimal> getBalance(@PathVariable Long accountId) {
        BigDecimal balance = accountService.getBalance(accountId);
        System.out.println("Balance: " + accountId + " is " + balance);
        return ResponseEntity.ok(balance);
    }

    @PreAuthorize("hasAnyRole('CUSTOMER','MANAGER')")
    @PostMapping("/{accountId}/deposit")
    public ResponseEntity<String> deposit(@PathVariable Long accountId, @RequestParam BigDecimal amount) {
        accountService.deposit(accountId, amount);
        return ResponseEntity.ok("Deposit successful");
    }    

    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping("/{accountId}/withdraw")
    public ResponseEntity<String> withdraw(@PathVariable Long accountId, @RequestParam BigDecimal amount) {
        accountService.withdraw(accountId, amount);
        return ResponseEntity.ok("Withdrawal successful");
    }

    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestBody FundTransferRequest request) {
        accountService.transferFund(request.fromAccountId, request.toAccountId, request.amount);
        return ResponseEntity.ok("Transfer successful");
    }    

    @Data
    public static class FundTransferRequest {
        private Long fromAccountId;
        private Long toAccountId;
        private BigDecimal amount;    
}
}