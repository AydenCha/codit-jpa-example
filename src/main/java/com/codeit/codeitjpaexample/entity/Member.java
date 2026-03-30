package com.codeit.codeitjpaexample.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity // 이 클래스가 JPA 엔티티임을 표시
@Getter // 모든 필드의 getter 자동 생성
@Setter // 모든 필드의 setter 자동 생성
@NoArgsConstructor // JPA 스펙상 기본 생성자 필요
public class Member { // 회원 정보를 저장하는 엔티티
    @Id // 기본 키(PK) 지정
    @GeneratedValue(strategy = GenerationType.SEQUENCE) // 시퀀스 전략으로 PK 생성
    private Long memberId; // 회원 식별자

    @Column(nullable = false, updatable = false, unique = true, length = 100) // 필수값 + 변경 불가 + 유니크
    private String email; // 이메일(회원의 고유 식별 값으로 사용)

    @Column(nullable = false) // null 허용 안 함
    private String name; // 회원 이름

    @Transient // DB 컬럼으로 저장되지 않음(메모리에서만 사용)
    private int age; // 나이(설명용 필드)

    @OneToMany(mappedBy = "member") // Member(1) : Order(N) 양방향 매핑
    // 양방향 매핑시, OneToMany에는 꼭 mappedBy 설정 필요
    // 대상은 외래키를 담당하는 필드를 명시해야 합니다. 이 부분은 꼭 이해하고 있어야 합니다.
    private List<Order> orders = new ArrayList<>(); // 주문 목록(초기화로 NPE 방지)

    // 양방향 연관관계를 안전하게 맞춰주는 편의 메서드
    public void addOrder(Order order) { // 회원에 주문을 추가하는 메서드
        orders.add(order); // 회원 컬렉션에 주문 추가
        if(order.getMember() == null) { // 주문 쪽에 회원이 아직 없다면
            order.addMember(this); // 주문에도 회원을 연결
        }
    }

    @Column(nullable = false) // null 허용 안 함
    private LocalDateTime createdAt = LocalDateTime.now(); // 생성 시간(예시용 기본값)

    @Column(nullable = false, name = "LAST_MODIFIED_AT") // 컬럼명 변경 + null 불가
    private LocalDateTime updatedAt = LocalDateTime.now(); // 수정 시간(예시용 기본값)
}
