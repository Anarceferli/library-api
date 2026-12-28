package com.example.library.loan;



import com.example.library.common.NotFoundException;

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
        return new LoanResponse( loaned.getId() , loaned.getMember().getId() , loaned.getBook().getId()  , loaned.getBorrowedAt() , loaned.getDueDate());
    }
}
