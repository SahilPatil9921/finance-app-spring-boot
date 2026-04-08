package com.financeapp.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.financeapp.dtos.DashboardResponse;
import com.financeapp.dtos.TransactionRequest;
import com.financeapp.dtos.TransactionResponse;
import com.financeapp.entities.Transaction;
import com.financeapp.entities.TransactionType;
import com.financeapp.entities.User;
import com.financeapp.repositories.TransactionRepository;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

  
    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

   
    public TransactionResponse createTransaction(TransactionRequest request, User user) {

        Transaction transaction = new Transaction();

        transaction.setAmount(request.getAmount());
        transaction.setType(request.getType());
        transaction.setCategory(request.getCategory());
        transaction.setDate(request.getDate());
        transaction.setDescription(request.getDescription());
        transaction.setUser(user);

        Transaction saved = transactionRepository.save(transaction);

        return mapToResponse(saved);
    }

    
    public List<Transaction> getUserTransactions(Long userId) {
        return transactionRepository.findByUserId(userId);
    }

 
    public TransactionResponse updateTransaction(Long id, TransactionRequest request, User user) {

        Transaction existing = getTransactionOrThrow(id);

        
        validateOwnership(existing, user);

        existing.setAmount(request.getAmount());
        existing.setCategory(request.getCategory());
        existing.setType(request.getType());
        existing.setDate(request.getDate());
        existing.setDescription(request.getDescription());

        Transaction updated = transactionRepository.save(existing);

        return mapToResponse(updated);
    }

    
    public void deleteTransaction(Long id, User user) {

        Transaction existing = getTransactionOrThrow(id);

       
        validateOwnership(existing, user);

        transactionRepository.delete(existing);
    }

    public List<Transaction> getByCategory(Long userId, String category) {
        return transactionRepository.findByUserIdAndCategory(userId, category);
    }

    
    public List<Transaction> getByUserAndType(Long userId, TransactionType type) {
        return transactionRepository.findByUserIdAndType(userId, type);
    }

    
    public DashboardResponse getDashboard(Long userId) {

        List<Transaction> transactions = transactionRepository.findByUserId(userId);

        double totalIncome = 0;
        double totalExpense = 0;

        for (Transaction t : transactions) {
            if (t.getType() == TransactionType.INCOME) {
                totalIncome += t.getAmount();
            } else {
                totalExpense += t.getAmount();
            }
        }

        return new DashboardResponse(totalIncome, totalExpense);
    }

   
    public Map<String, Double> getCategorySummary(Long userId) {

        List<Transaction> transactions = transactionRepository.findByUserId(userId);

        Map<String, Double> map = new HashMap<>();

        for (Transaction t : transactions) {
            map.put(
                t.getCategory(),
                map.getOrDefault(t.getCategory(), 0.0) + t.getAmount()
            );
        }

        return map;
    }

 
    private Transaction getTransactionOrThrow(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
    }

    
    private void validateOwnership(Transaction transaction, User user) {
        if (!transaction.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized access");
        }
    }

    
    public TransactionResponse mapToResponse(Transaction transaction) {
        return new TransactionResponse(
                transaction.getId(),
                transaction.getAmount(),
                transaction.getType(),
                transaction.getCategory(),
                transaction.getDate(),
                transaction.getDescription()
        );
    }
}