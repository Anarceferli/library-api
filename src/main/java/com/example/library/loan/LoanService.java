package com.example.library.loan;



import com.example.library.common.NotFoundException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.library.book.Book;
import com.example.library.book.BookRepository;
import com.example.library.common.BusinessException;
import com.example.library.loan.dto.CreateLoanRequest;
import com.example.library.loan.dto.LoanResponse;
import com.example.library.member.Member;
import com.example.library.member.MemberRepository;

@Service
public class LoanService {
    private final BookRepository bookRepository;
    private final LoanRepository loanRepository;
    private final MemberRepository memberRepository;
    LoanService(BookRepository bookRepository , MemberRepository memberRepository , LoanRepository loanRepository){
        this.bookRepository=bookRepository;
        this.memberRepository=memberRepository;
        this.loanRepository=loanRepository;

    }
    @Transactional
    public LoanResponse loan(CreateLoanRequest request){
         Book book = bookRepository.findById(request.bookId())
            .orElseThrow(() -> new NotFoundException("Book not found"));
        Member member = memberRepository.findById(request.memberId())
            .orElseThrow(() -> new NotFoundException("Member is not found"));
        
        if(book.getAvailableCopies()<=0){
            throw new BusinessException("The book is not have avaible copies.");
        }
        if(loanRepository.countByMemberIdAndReturnedAtIsNull(member.getId())>=3){
             throw new BusinessException("You have loaned more than 3 books");

        }
        if(loanRepository.existsByBookIdAndMemberIdAndReturnedAtIsNull(book.getId(), member.getId())){
             throw new BusinessException("You have already loaned this book");
        }
        book.setAvailableCopies(book.getAvailableCopies()-1);
        Loan loaned= new Loan(book ,member);
        loanRepository.save(loaned);
        return new LoanResponse( loaned.getId() , loaned.getMember().getId() , loaned.getBook().getId()  , loaned.getBorrowedAt() , loaned.getDueDate(), loaned.getReturnedAt());
    }
    @Transactional
    public LoanResponse returned(Long id){
        Loan loan = loanRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("The loan id not found."));
        if(loan.getReturnedAt() != null){
            throw new BusinessException("You already returned this book");
        }
        Book book = loan.getBook();
        book.setAvailableCopies(book.getAvailableCopies()+1);
        loan.setReturnedAt(LocalDateTime.now());
        loanRepository.save(loan);
        return new LoanResponse( loan.getId() , loan.getMember().getId() , loan.getBook().getId()  , loan.getBorrowedAt() , loan.getDueDate(), loan.getReturnedAt());


    }
    public LoanResponse getById(Long id){
         Loan loan = loanRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("The loan id not found."));
        return new LoanResponse( loan.getId() , loan.getMember().getId() , loan.getBook().getId()  , loan.getBorrowedAt() , loan.getDueDate(), loan.getReturnedAt());
    }
    public List<LoanResponse> getAllLoans(Long id){
         Member member = memberRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("The member not found."));
       List<Loan> loans = loanRepository.findByMemberId(id);
        List<LoanResponse> responses = new ArrayList<>();
        for (Loan loan : loans) {
            responses.add(new LoanResponse(loan.getId(),loan.getMember().getId(),loan.getBook().getId(),loan.getBorrowedAt(),loan.getDueDate(),loan.getReturnedAt()));
        }

        return responses;
    }
    public List<LoanResponse> getOverdue(){
        LocalDateTime time = LocalDateTime.now();
        List<Loan> loans = loanRepository.findByDueDateBeforeAndReturnedAtIsNull(time);
        List<LoanResponse> responses = new ArrayList<>();
         for (Loan loan : loans) {
            responses.add(new LoanResponse(loan.getId(),loan.getMember().getId(),loan.getBook().getId(),loan.getBorrowedAt(),loan.getDueDate(),loan.getReturnedAt()));
        }

        return responses;
    }

}   
