package com.codeit.codeitjpaexample.entity; // 패키지 선언: 엔티티 모음

import jakarta.persistence.*; // JPA 어노테이션 모음
import lombok.Getter; // getter 자동 생성
import lombok.NoArgsConstructor; // 기본 생성자 자동 생성
import lombok.Setter; // setter 자동 생성

import java.time.LocalDateTime; // 날짜/시간 타입

@Entity // 이 클래스가 JPA 엔티티임을 표시
@NoArgsConstructor // JPA 스펙상 기본 생성자 필요
@Getter // 모든 필드의 getter 자동 생성
@Setter // 모든 필드의 setter 자동 생성
@Table(name = "ORDERS") // 테이블명 지정(ORDER는 예약어일 수 있음)
public class Order { // 주문 정보를 저장하는 엔티티
    @Id // 기본 키(PK) 지정
    @GeneratedValue(strategy = GenerationType.IDENTITY) // DB IDENTITY 전략 사용
    private Long orderId; // 주문 식별자

    @Enumerated(EnumType.STRING) // enum 값을 문자열로 저장
    private OrderStatus orderStatus = OrderStatus.ORDER_REQUEST; // 주문 상태 기본값

    @Column(nullable = false) // null 허용 안 함
    private LocalDateTime createdAt = LocalDateTime.now(); // 생성 시간(예시용 기본값)

    @Column(nullable = false, name = "LAST_MODIFIED_AT") // 컬럼명 변경 + null 불가
    private LocalDateTime modifiedAt = LocalDateTime.now(); // 수정 시간(예시용 기본값)

    @ManyToOne // 주문(N) : 회원(1) 다대일 관계
    @JoinColumn(name = "MEMBER_ID") // 외래키(FK) 컬럼명 지정
    // @ManyToOne의 경우 참고해야 하는 컬럼명을 꼭 @JoinColumn을 통해 명시해야 합니다.
    private Member member; // 주문을 생성한 회원

    // 양방향 연관관계를 안전하게 맞춰주는 편의 메서드
    public void addMember(Member member) { // 주문에 회원을 연결하는 메서드
        this.member = member; // 현재 주문의 회원 설정
        if(!member.getOrders().contains(this)) { // 회원 컬렉션에 이 주문이 없다면
            member.addOrder(this); // 회원 쪽에도 주문 추가
        }
    }

    @Getter // enum 내부 필드의 getter 자동 생성
    public enum OrderStatus { // 주문 상태를 의미하는 enum
        ORDER_REQUEST(1, "주문 요청"), // 1단계: 주문 요청
        ORDER_CONFIRM(2, "주문 확정"), // 2단계: 주문 확정
        ORDER_COMPLETE(3, "주문 완료"), // 3단계: 주문 완료
        ORDER_PAYED(4, "결제 완료"), // 4단계: 결제 완료
        ORDER_CANCEL(4, "주문 취소"); // 취소 상태(예시)

        private int stepNumber; // 단계 번호
        private String stepDescription; // 단계 설명

        OrderStatus(int stepNumber, String stepDescription) { // enum 생성자
            this.stepNumber = stepNumber; // 단계 번호 저장
            this.stepDescription = stepDescription; // 단계 설명 저장
        }
    }
}
