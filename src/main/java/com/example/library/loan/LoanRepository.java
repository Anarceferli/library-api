package com.example.library.loan;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;



public interface LoanRepository extends JpaRepository<Loan , Long>{
    long countByMemberIdAndReturnedAtIsNull(Long memberId);
    boolean existsByBookIdAndMemberIdAndReturnedAtIsNull(Long bookId, Long memberId);
    List<Loan> findByMemberId(Long memberId);
    List<Loan> findByDueDateBeforeAndReturnedAtIsNull(LocalDateTime time);
    boolean existsByBookId(Long bookId);
}
