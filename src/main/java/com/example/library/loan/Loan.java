package com.example.library.loan;

import com.example.library.member.Member;

import java.time.LocalDateTime;

import com.example.library.book.Book;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity

public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @ManyToOne
    @JoinColumn(nullable = false)
    Book book;
    @ManyToOne
    @JoinColumn(nullable = false)
    Member member;
    LocalDateTime borrowedAt;
    LocalDateTime dueDate;
    LocalDateTime returnedAt;
    public void setReturnedAt(LocalDateTime returnedAt) {
        this.returnedAt = returnedAt;
    }
    public Long getId() {
        return id;
    }
    public Book getBook() {
        return book;
    }
    public Member getMember() {
        return member;
    }
    public LocalDateTime getBorrowedAt() {
        return borrowedAt;
    }
    public LocalDateTime getDueDate() {
        return dueDate;
    }
    public LocalDateTime getReturnedAt() {
        return returnedAt;
    }
    Loan(){

    }
    Loan( Book book , Member member){
        this.book=book;
        this.member=member;
        this.borrowedAt= LocalDateTime.now();
        this.dueDate= borrowedAt.plusDays(14);
        this.returnedAt=null;

    }
}
