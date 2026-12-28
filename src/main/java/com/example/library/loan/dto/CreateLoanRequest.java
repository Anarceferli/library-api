package com.example.library.loan.dto;


import jakarta.validation.constraints.NotNull;

public record CreateLoanRequest(
    @NotNull Long bookId,
@NotNull  Long memberId
) {
} 
