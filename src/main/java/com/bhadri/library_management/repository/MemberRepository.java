package com.bhadri.library_management.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bhadri.library_management.entity.Member;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {

}
