package com.codeit.codeitjpaexample.entity; // 패키지 선언: 엔티티 모음

import jakarta.persistence.*; // JPA 어노테이션 모음
import lombok.Getter; // getter 자동 생성
import lombok.NoArgsConstructor; // 기본 생성자 자동 생성
import lombok.Setter; // setter 자동 생성

import java.time.LocalDateTime; // 날짜/시간 타입

@NoArgsConstructor // JPA 스펙상 기본 생성자 필요
@Getter // 모든 필드의 getter 자동 생성
@Setter // 모든 필드의 setter 자동 생성
@Entity // JPA 엔티티 선언
public class Coffee { // 커피 엔티티
    @Id // 기본 키 지정
    @GeneratedValue(strategy = GenerationType.IDENTITY) // DB IDENTITY 전략 사용
    private long coffeeId; // 커피 식별자

    @Column(nullable = false, length = 50) // 컬럼 제약 조건
    private String korName; // 한글 이름

    @Column(nullable = false, length = 50) // 컬럼 제약 조건
    private String engName; // 영문 이름

    @Column(nullable = false) // null 허용 안 함
    private int price; // 가격

    @Column(nullable = false, length = 3) // 컬럼 제약 조건
    private String coffeeCode; // 커피 코드

    @Column(nullable = false) // null 허용 안 함
    private LocalDateTime createdAt = LocalDateTime.now(); // 생성 시간

    @Column(nullable = false, name = "LAST_MODIFIED_AT") // 컬럼명 매핑 + null 불가
    private LocalDateTime modifiedAt = LocalDateTime.now(); // 수정 시간
}
