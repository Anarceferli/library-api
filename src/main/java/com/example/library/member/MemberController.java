package com.example.library.member;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;


import com.example.library.member.dto.MemberCreateRequest;
import com.example.library.member.dto.MemberResponse;


import jakarta.validation.Valid;

@RestController
@RequestMapping("/members")
public class MemberController {
    private final MemberService memberService;
    MemberController(MemberService memberService){
        this.memberService=memberService;

    }
    

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public MemberResponse create(@RequestBody @Valid MemberCreateRequest request){
        return memberService.create( request);

    }
    @GetMapping("/{id}")
    public MemberResponse getById(@Valid @PathVariable Long id){
        return memberService.findById(id);
    }



}
