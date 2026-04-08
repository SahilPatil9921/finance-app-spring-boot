package com.financeapp.dtos;

import java.time.LocalDate;

import com.financeapp.entities.TransactionType;

public class TransactionResponse {

    private Long id;
    private Double amount;
    private TransactionType type;
    private String category;
    private LocalDate date;
    private String description;

    public TransactionResponse(Long id, Double amount, TransactionType type,
                               String category, LocalDate date, String description) {
        this.id = id;
        this.amount = amount;
        this.type = type;
        this.category = category;
        this.date = date;
        this.description = description;
    }

	public Long getId() {
		return id;
	}

	public Double getAmount() {
		return amount;
	}

	public TransactionType getType() {
		return type;
	}

	public String getCategory() {
		return category;
	}

	public LocalDate getDate() {
		return date;
	}

	public String getDescription() {
		return description;
	}

    
}