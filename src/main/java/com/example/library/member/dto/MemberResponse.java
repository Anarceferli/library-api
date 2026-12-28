package com.example.library.member.dto;

import java.time.LocalDateTime;

public record MemberResponse(String fullname , String email , Long id , LocalDateTime createdAt) {
} 
