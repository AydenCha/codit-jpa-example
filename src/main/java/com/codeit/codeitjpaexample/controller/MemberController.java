package com.codeit.codeitjpaexample.controller; // 패키지 선언: 컨트롤러 계층

import com.codeit.codeitjpaexample.entity.Member; // 요청/응답에 사용할 엔티티
import com.codeit.codeitjpaexample.service.MemberService; // 비즈니스 로직 서비스
import lombok.RequiredArgsConstructor; // final 필드 생성자 자동 생성
import org.springframework.data.domain.Page; // 페이징 결과 타입
import org.springframework.data.domain.Pageable; // 페이징 정보 인터페이스
import org.springframework.web.bind.annotation.*; // 스프링 MVC 어노테이션 모음

import java.util.List; // 목록 반환 타입

@RestController // REST API 컨트롤러 선언
@RequiredArgsConstructor // final 필드 주입용 생성자 자동 생성
@RequestMapping("/members") // 공통 URL 경로 지정
public class MemberController { // 회원 관련 API
    private final MemberService memberService; // 서비스 의존성

    // 회원 생성 요청을 처리하는 메서드
    @PostMapping // POST /members
    public Member postMember(@RequestBody Member member) { // 요청 본문을 Member로 매핑
        return memberService.createMember(member); // 회원 생성 후 반환
    }

    // 회원 목록을 페이지 단위로 조회하는 메서드
    @GetMapping // GET /members
    public List<Member> getMembers(@RequestParam("page") int page,
                                   @RequestParam("size") int size) { // 쿼리 파라미터로 페이징 받기
        Page<Member> members = memberService.findMembers(page, size); // 서비스에서 페이징 조회
        Pageable pageInfo = members.getPageable(); // 현재 페이지 정보(예시)
        return members.getContent(); // 실제 회원 목록 반환
    }

    // 특정 회원의 정보를 수정하는 메서드
    @PatchMapping("/{member-id}") // PATCH /members/{member-id}
    public Member updateMember(@PathVariable("member-id") Long memberId, @RequestBody Member member) { // 경로 변수와 본문 받기
        member.setMemberId(memberId); // 요청 본문에 id 주입
        return memberService.updateMember(member); // 회원 수정 후 반환
    }
}
