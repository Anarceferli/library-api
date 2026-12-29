package com.example.library.member;

import org.springframework.stereotype.Service;


import com.example.library.common.BusinessException;
import com.example.library.common.NotFoundException;
import com.example.library.member.dto.MemberCreateRequest;
import com.example.library.member.dto.MemberResponse;

import jakarta.transaction.Transactional;

@Service
public class MemberService {
    private final MemberRepository memberRepository;
    MemberService(MemberRepository memberRepository){
        this.memberRepository=memberRepository;

    }
    @Transactional
    public MemberResponse create(MemberCreateRequest request){
        if(memberRepository.existsByEmail(request.email())){
            throw new BusinessException("This Email is already exsists");
        }
        Member member = new Member(  request.fullname() , request.email());
        Member created = memberRepository.save(member);
        return new MemberResponse(  created.getFullname() , created.getEmail() , created.getId() , created.getCreatedAt());

    }
    public MemberResponse findById(Long id){
       Member find = memberRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Bu id`de isdifadeci tapilmadi"));
        return  new MemberResponse(find.getFullname(), find.getEmail() , find.getId() , find.getCreatedAt());
    }
    
}
