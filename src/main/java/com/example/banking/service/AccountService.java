package com.example.banking.service;
import com.example.banking.entity.Transaction;  
import com.example.banking.repository.AccountRepository;
import com.example.banking.repository.TransactionRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.example.banking.entity.TransactionType;
import com.example.banking.entity.Account;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.access.AccessDeniedException;
@Service
public class AccountService {

@Autowired
private AccountRepository accountRepository;

@Autowired
private TransactionRespository transactionRespository;

public BigDecimal getBalance(Long accountId) {
    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    String username = auth.getName();
    boolean isManager = auth.getAuthorities().stream()
        .anyMatch(r -> r.getAuthority().equals("ROLE_MANAGER"));

    Account account = accountRepository.findById(accountId)
        .orElseThrow(() -> new RuntimeException("Account not found"));

    String accountOwnerUsername = "cust1";

    if (isManager) {
        return account.getBalance();
    }

    if (username.equals(accountOwnerUsername)) {
        return account.getBalance();
    }

    throw new AccessDeniedException("You are not authorized to view this account");
}


@Transactional
public void deposit(Long accountId, BigDecimal amount) {
    System.out.println("Deposit called for account: " + accountId + " amount: " + amount);
    Account account = accountRepository.findById(accountId)
            .orElseThrow(() -> new RuntimeException("Account not found"));      
    account.setBalance(account.getBalance().add(amount));
    accountRepository.save(account);        
    Transaction transaction = new Transaction();
    transaction.setAccount(account);
    transaction.setAmount(amount);
    transaction.setTimestamp(LocalDateTime.now());
    transaction.setType(TransactionType.DEPOSIT);
    transactionRespository.save(transaction);   
}

@Transactional
public void transferFund(Long fromAccountId, Long toAccountId, BigDecimal amount) {
   if(fromAccountId.equals(toAccountId)){
        throw new RuntimeException("Cannot transfer to the same account");
    }        
    withdraw(fromAccountId, amount);
    deposit(toAccountId, amount);
}

@Transactional
public void withdraw(Long accountId, BigDecimal amount) {
    Account account = accountRepository.findById(accountId)
            .orElseThrow(() -> new RuntimeException("Account not found"));

    if (account.getBalance().compareTo(amount) < 0) {
        throw new RuntimeException("Insufficient balance");
    }

    account.setBalance(account.getBalance().subtract(amount));
    accountRepository.save(account);

    Transaction transaction = Transaction.builder()
            .account(account)
            .amount(amount.negate())
            .type(TransactionType.WITHDRAWAL)
            .timestamp(LocalDateTime.now())
            .description("Withdrawal of " + amount)
            .build();

    transactionRespository.save(transaction);
}
}