package com.example.library.member;


import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;

@Entity
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(nullable = false)
    String fullname;
    @Column(nullable = false , unique = true)
    @Email
    String email;
    LocalDateTime createdAt;
    public Long getId() {
        return id;
    }
    public String getFullname() {
        return fullname;
    }
    public void setFullname(String fullname) {
        this.fullname = fullname;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    Member(){

    }
    Member( String fullname, String email){
        this.fullname=fullname;
        this.email=email;
        this.createdAt= LocalDateTime.now();
    }
    
    
}
