package com.example.library.member.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record MemberCreateRequest(
@NotBlank String fullname,
@NotBlank @Email String email)
 {
} 
