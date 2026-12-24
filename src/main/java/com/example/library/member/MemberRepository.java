package com.example.library.member;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member , Long>{
    List<Member> findByFullname(String fullname);
    Optional<Member> findByEmail(String email);
    boolean existsByEmail(String email);
    
} 
