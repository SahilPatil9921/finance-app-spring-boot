package com.financeapp.controllers;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.financeapp.dtos.ApiResponse;
import com.financeapp.dtos.TransactionRequest;
import com.financeapp.dtos.TransactionResponse;
import com.financeapp.entities.Transaction;
import com.financeapp.entities.TransactionType;
import com.financeapp.entities.User;
import com.financeapp.security.CustomUserDetails;
import com.financeapp.services.TransactionService;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ApiResponse<TransactionResponse> createTransaction(
            @Valid @RequestBody TransactionRequest request,
            Authentication authentication) {

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();

        TransactionResponse response = transactionService.createTransaction(request, user);

        return ApiResponse.success("Transaction created successfully", response);
    }

    
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST','VIEWER')")
    @GetMapping
    public ApiResponse<List<TransactionResponse>> getTransactions(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) TransactionType type,
            Authentication authentication) {

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();

        List<Transaction> transactions;

        if (category != null) {
            transactions = transactionService.getByCategory(user.getId(), category);
        } else if (type != null) {
            transactions = transactionService.getByUserAndType(user.getId(), type);
        } else {
            transactions = transactionService.getUserTransactions(user.getId());
        }

        List<TransactionResponse> response = transactions.stream()
                .map(transactionService::mapToResponse) // ✅ FIXED HERE
                .toList();

        return ApiResponse.success("Transactions fetched successfully", response);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ApiResponse<TransactionResponse> updateTransaction(
            @PathVariable Long id,
            @Valid @RequestBody TransactionRequest request,
            Authentication authentication) {

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();

        TransactionResponse response = transactionService.updateTransaction(id, request, user);

        return ApiResponse.success("Transaction updated successfully", response);
    }

  
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ApiResponse<Object> deleteTransaction(
            @PathVariable Long id,
            Authentication authentication) {

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();

        transactionService.deleteTransaction(id, user);

        return ApiResponse.success("Deleted successfully");
    }
}