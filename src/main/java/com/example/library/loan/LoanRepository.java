package com.example.library.loan;

import org.springframework.data.jpa.repository.JpaRepository;



public interface LoanRepository extends JpaRepository<Loan , Long>{
    long countByMemberIdAndReturnedAtIsNull(Long memberId);
    boolean existsByBookIdAndMemberIdAndReturnedAtIsNull(Long bookId, Long memberId);
    
}
