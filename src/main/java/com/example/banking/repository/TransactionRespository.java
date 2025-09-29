package com.example.banking.repository;
import com.example.banking.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

public interface TransactionRespository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByAccountId(Long accountId);
}