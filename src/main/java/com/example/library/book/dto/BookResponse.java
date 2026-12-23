package com.example.library.book.dto;

import jakarta.validation.constraints.NotBlank;

public record BookResponse(Long id , String author , String title , int availableCopies , int totalCopies , String  isbn )  {

   
}
