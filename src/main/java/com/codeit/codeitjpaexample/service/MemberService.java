package com.codeit.codeitjpaexample.service; // 패키지 선언: 서비스 계층

import com.codeit.codeitjpaexample.entity.Member; // 비즈니스 대상 엔티티
import com.codeit.codeitjpaexample.repository.MemberRepository; // 데이터 접근 리포지토리
import lombok.RequiredArgsConstructor; // final 필드 생성자 자동 생성
import org.springframework.data.domain.Page; // 페이지 결과 타입
import org.springframework.data.domain.PageRequest; // 페이지 요청 생성 유틸리티
import org.springframework.data.domain.Pageable; // 페이지 요청 인터페이스
import org.springframework.data.domain.Sort; // 정렬 조건
import org.springframework.stereotype.Service; // 서비스 빈 표시

import java.util.List; // 목록 반환 타입
import java.util.NoSuchElementException; // 조회 실패 예외

@Service // 스프링이 이 클래스를 서비스로 관리
@RequiredArgsConstructor // final 필드 주입용 생성자 자동 생성
public class MemberService { // 회원 관련 비즈니스 로직
    private final MemberRepository memberRepository; // 리포지토리 의존성

    // 회원을 저장(생성)하는 메서드
    public Member createMember(Member member) { // 회원 생성 메서드
        return memberRepository.save(member); // 저장 후 영속 엔티티 반환
    }

    // 이름으로 회원 목록을 조회하는 메서드(JPQL 사용)
    public List<Member> findMembersByUsername(String username) { // 이름으로 회원 목록 조회
        return memberRepository.findByNameUsingJPQL(username); // JPQL 쿼리 실행
    }

    // 이메일로 회원 단건을 조회하는 메서드
    public Member findMemberByEmail(String email) { // 이메일로 회원 단건 조회
        return memberRepository.findByEmail(email) // Optional로 조회
                .orElseThrow(() -> new NoSuchElementException("Member with email " + email + " not found")); // 없으면 예외
    }

    // 회원 정보를 수정하는 메서드(예: 이메일 변경)
    public Member updateMember(Member member) { // 회원 정보 수정
        Member findMember = memberRepository.findById(member.getMemberId()) // id로 기존 회원 조회
                .orElseThrow(() -> new NoSuchElementException("Member with id " + member.getMemberId() + " not found")); // 없으면 예외

        findMember.setEmail(member.getEmail()); // 이메일 변경
        return memberRepository.save(findMember); // 변경 내용 저장
    }

//    public Page<Member> findMembers(Pageable pageable) {} // Pageable을 직접 받는 예시(미사용)

    // 페이지 번호와 크기로 회원 목록을 조회하는 메서드
    public Page<Member> findMembers(int page, int size) { // 페이지 번호와 크기로 조회
        Pageable pageable = PageRequest.of(page, size,
                Sort.by("createdAt").descending()); // 생성일 기준 내림차순 정렬
        Page<Member> members = memberRepository.findAll(pageable); // 페이징 조회 실행
        return members; // 페이지 결과 반환
    }
}
