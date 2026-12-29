package com.example.library.loan.dto;

import java.time.LocalDateTime;

public record LoanResponse(Long id , Long memberId , Long bookId , LocalDateTime borrowedAt , LocalDateTime dueDate , LocalDateTime returnedAt) {
} 
