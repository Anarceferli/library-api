package com.example.library.loan;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.library.loan.dto.CreateLoanRequest;
import com.example.library.loan.dto.LoanResponse;

import jakarta.validation.Valid;

@RestController

@RequestMapping("/loans")
public class LoanController {
    private final LoanService loanService;
    LoanController(LoanService loanService){
        this.loanService=loanService;
    }
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public LoanResponse loan( @RequestBody @Valid CreateLoanRequest request){
        return loanService.loan(request);


    }
    @PostMapping("/{id}/return")

    public LoanResponse returned(@PathVariable Long id){
        return loanService.returned(id);
    }
    @GetMapping("/{id}")
    public LoanResponse getById(@PathVariable Long id){
        return loanService.getById(id);
    }
    @GetMapping("/overdue")
    public List<LoanResponse> getOverdue(){
        return loanService.getOverdue();

    }
 }
