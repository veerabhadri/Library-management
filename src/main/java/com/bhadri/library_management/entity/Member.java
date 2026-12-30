package com.bhadri.library_management.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique = true, nullable = false)
    private String email;
    private boolean active;
    @Enumerated(EnumType.STRING)
    private MembershipType membershipType;
    private BigDecimal unpaidFine = BigDecimal.ZERO;

    @OneToMany(mappedBy = "member")
    @JsonManagedReference
    private List<Loan> loans = new ArrayList<>();

    public Member() {
    }

    public Member(Long id, String name, String email, boolean active, MembershipType membershipType, BigDecimal unpaidFine,
            List<Loan> loans) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.active = active;
        this.membershipType = membershipType;
        this.unpaidFine = unpaidFine != null ? unpaidFine : BigDecimal.ZERO;
        this.loans = loans != null ? loans : new ArrayList<>();
    }

    public enum MembershipType {
        STANDARD,
        PREMIUM
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean getActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public MembershipType getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(MembershipType membershipType) {
        this.membershipType = membershipType;
    }

    public BigDecimal getUnpaidFine() {
        return unpaidFine;
    }

    public void setUnpaidFine(BigDecimal unpaidFine) {
        this.unpaidFine = unpaidFine;
    }

    public List<Loan> getLoans() {
        return loans;
    }

    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }

}
