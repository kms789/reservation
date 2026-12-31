package com.kevin.reservation.member;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Transactional
public class MemberRepositoryTest {

    @Autowired
    private MemberRepository memberRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void saveAndFindMember() {
        Member member = new Member("Kevin");
        Member savedMember = memberRepository.saveAndFlush(member);
        assertNotNull(savedMember.getId());
        entityManager.clear();
        Member foundMember = memberRepository.findById(savedMember.getId()).orElseThrow();
        assertEquals("Kevin", foundMember.getName());
    }

}
