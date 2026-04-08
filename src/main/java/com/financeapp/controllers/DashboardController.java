package com.financeapp.controllers;

import java.util.Map;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.financeapp.dtos.ApiResponse;
import com.financeapp.dtos.DashboardResponse;
import com.financeapp.entities.User;
import com.financeapp.security.CustomUserDetails;
import com.financeapp.services.TransactionService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final TransactionService transactionService;

   
    public DashboardController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

   
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST')")
    @GetMapping("/summary")
    public ApiResponse<DashboardResponse> getSummary(Authentication authentication) {

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();

        DashboardResponse response = transactionService.getDashboard(user.getId());

        return ApiResponse.success("Dashboard summary fetched successfully", response);
    }

    
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST')")
    @GetMapping("/category")
    public ApiResponse<Map<String, Double>> getCategory(Authentication authentication) {

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();

        Map<String, Double> response = transactionService.getCategorySummary(user.getId());

        return ApiResponse.success("Category summary fetched successfully", response);
    }
}