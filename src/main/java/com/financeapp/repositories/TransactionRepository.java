package com.financeapp.repositories;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.financeapp.entities.Transaction;
import com.financeapp.entities.TransactionType;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByUserId(Long userId);

    List<Transaction> findByType(TransactionType type);

    List<Transaction> findByCategory(String category);

    List<Transaction> findByUserIdAndCategory(Long userId, String category);

    List<Transaction> findByUserIdAndType(Long userId, TransactionType type);
}