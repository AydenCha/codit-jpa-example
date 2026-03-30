package com.codeit.codeitjpaexample.config; // 패키지 선언: 설정 클래스 모음

import com.codeit.codeitjpaexample.entity.Member; // 예제에서 사용할 엔티티
import com.codeit.codeitjpaexample.entity.Order; // 예제에서 사용할 엔티티
import com.codeit.codeitjpaexample.repository.MemberRepository; // 리포지토리 예제용
import jakarta.persistence.EntityManager; // 영속성 컨텍스트 관리 인터페이스
import jakarta.persistence.EntityManagerFactory; // EntityManager 생성 팩토리
import jakarta.persistence.EntityTransaction; // 트랜잭션 제어 인터페이스
import org.springframework.boot.CommandLineRunner; // 애플리케이션 시작 시 실행
import org.springframework.context.annotation.Bean; // 빈 등록 어노테이션
import org.springframework.context.annotation.Configuration; // 설정 클래스 표시

import java.util.List; // 컬렉션 타입(예제용)

@Configuration // 스프링 설정 클래스임을 표시
public class JpaBasicConfig { // JPA 기본 동작을 실습하기 위한 설정/예제 클래스
    private EntityManager em; // 영속성 컨텍스트 접근용
    private EntityTransaction tx; // 트랜잭션 제어용
    private MemberRepository memberRepository; // 리포지토리 접근용

    public JpaBasicConfig(MemberRepository memberRepository) { // 생성자 주입
        this.memberRepository = memberRepository; // 리포지토리 저장
    }

    // 애플리케이션 시작 시 예제 메서드를 실행하기 위한 러너
    @Bean // 스프링 빈 등록
    public CommandLineRunner testJpaBasicRunner(EntityManagerFactory emFactory) { // 앱 시작 시 실행될 러너
        this.em = emFactory.createEntityManager(); // EntityManager 생성
        this.tx = em.getTransaction(); // 트랜잭션 객체 획득

        return args -> { // 애플리케이션 시작 후 실행되는 람다
            example01(); // 예제 1: 기본 영속화와 조회 흐름 확인
            example02(); // 예제 2: 커밋 이후 조회와 null 확인
            example03(); // 예제 3: 여러 엔티티를 한 트랜잭션에 저장
            example04(); // 예제 4: 변경 감지(Dirty Checking)
            example05(); // 예제 5: 엔티티 삭제
            example06(); // 예제 6: Spring Data JPA 기본 메서드
            example07(); // 예제 7: JPQL 조회
            example08(); // 예제 8: 네이티브 쿼리 조회
            mappingManyToOne(); // 예제 9: 다대일 단방향 매핑
            mappingManyToOneBinaryDirection(); // 예제 10: 다대일 양방향 매핑
        };
    }

    // 예제 1: 영속화(persist) 후 조회(find)까지 기본 흐름을 확인
    private void example01() { // 영속성 컨텍스트 기본 조회 예제
        tx.begin(); // 트랜잭션 시작
        Member member = new Member(); // 회원 엔티티 생성
        member.setEmail("lucky@google.com"); // 이메일 설정
        member.setName("김러키"); // 이름 설정
        member.setAge(8); // 나이 설정(영속화 안 됨)

        em.persist(member); // 새로운 회원 영속화

        Member resultMember = em.find(Member.class, 1L); // 영속화 된 데이터 조회
        System.out.println(resultMember); // 조회 결과 출력
        tx.commit(); // 트랜잭션 커밋
    }

    // 예제 2: 커밋 이후 조회와 존재하지 않는 ID 조회 결과(null)를 확인
    private void example02() { // 커밋 이후 조회 예제
        tx.begin(); // 트랜잭션 시작
        Member member = new Member(); // 회원 엔티티 생성
        member.setEmail("lucky@google.com"); // 이메일 설정
        member.setName("김러키"); // 이름 설정
        member.setAge(8); // 나이 설정(영속화 안 됨)

        em.persist(member); // 회원 영속화

        tx.commit(); // 트랜잭션 커밋

        Member resultMember1 = em.find(Member.class, 1L); // ID=1 조회
        System.out.println(resultMember1); // 조회 결과 출력

        Member resultMember2 = em.find(Member.class, 2L); // ID=2 조회(없을 수 있음)
        System.out.println(resultMember2 == null); // null 여부 출력
    }

    // 예제 3: 한 트랜잭션에서 여러 엔티티를 저장하는 흐름 확인
    private void example03() { // 여러 엔티티 저장 예제
        tx.begin(); // 트랜잭션 시작

        Member member1 = new Member(); // 첫 번째 회원 생성
        member1.setEmail("lucky@google.com"); // 첫 번째 이메일
        member1.setName("김러키"); // 첫 번째 이름
        member1.setAge(8); // 첫 번째 나이(영속화 안 됨)

        Member member2 = new Member(); // 두 번째 회원 생성
        member2.setEmail("latte@google.com"); // 두 번째 이메일
        member2.setName("김라떼"); // 두 번째 이름
        member2.setAge(10); // 두 번째 나이(영속화 안 됨)

        em.persist(member1); // 첫 번째 회원 영속화
        em.persist(member2); // 두 번째 회원 영속화

        tx.commit(); // 트랜잭션 커밋
    }

    // 예제 4: 변경 감지(Dirty Checking)로 update가 자동 반영되는지 확인
    private void example04() { // 변경 감지(Dirty Checking) 예제
        tx.begin(); // 트랜잭션 시작
        Member member = new Member(); // 회원 생성
        member.setEmail("lucky@google.com"); // 이메일 설정
        member.setName("김러키"); // 이름 설정
        member.setAge(8); // 나이 설정(영속화 안 됨)
        em.persist(member); // 회원 저장

        tx.commit(); // 트랜잭션 커밋
        tx.begin(); // 새 트랜잭션 시작
        Member member1 = em.find(Member.class, 1L); // 회원 조회
        member1.setEmail("latte@naver.com"); // 이메일 수정
        tx.commit(); // 커밋 시 변경 감지로 업데이트 반영
    }

    // 예제 5: remove로 엔티티 삭제 흐름을 확인
    private void example05() { // 삭제 예제
        tx.begin(); // 트랜잭션 시작
        Member member = new Member(); // 회원 생성
        member.setEmail("lucky@google.com"); // 이메일 설정
        member.setName("김러키"); // 이름 설정
        member.setAge(8); // 나이 설정(영속화 안 됨)
        em.persist(member); // 회원 저장
        em.flush(); // 즉시 SQL 반영(예시)
        tx.commit(); // 트랜잭션 커밋

        tx.begin(); // 새 트랜잭션 시작
        Member findMember = em.find(Member.class, 1L); // 회원 조회
        em.remove(findMember); // 회원 삭제
        tx.commit(); // 트랜잭션 커밋
    }

    // 예제 6: Spring Data JPA 기본 메서드(save/findById/findByEmail) 사용 확인
    private void example06() { // 리포지토리 기본 메서드 예제
        Member member = new Member(); // 회원 생성
        member.setEmail("lucky@google.com"); // 이메일 설정
        member.setName("김러키"); // 이름 설정
        member.setAge(8); // 나이 설정(영속화 안 됨)
        memberRepository.save(member); // 저장
        memberRepository.findById(1L); // ID로 조회
        System.out.println(memberRepository.findByEmail("lucky@google.com")); // 이메일 조회
    }

    // 예제 7: JPQL로 이름 조건 조회를 수행하는 흐름 확인
    private void example07() { // JPQL 조회 예제
        Member createMember = new Member(); // 회원 생성
        createMember.setEmail("lucky@google.com"); // 이메일
        createMember.setName("김러키"); // 이름
        createMember.setAge(8); // 나이(영속화 안 됨)

        memberRepository.save(createMember); // 저장
        List<Member> findMembers =
                memberRepository.findByNameUsingJPQL("김러키"); // JPQL로 조회
        System.out.println(findMembers); // 조회 결과 출력
    }

    // 예제 8: 네이티브 SQL로 조회를 수행하는 흐름 확인
    private void example08() { // 네이티브 쿼리 예제
        Member createMember = new Member(); // 회원 생성
        createMember.setEmail("lucky@google.com"); // 이메일
        createMember.setName("김러키"); // 이름
        createMember.setAge(28); // 나이(영속화 안 됨)
        memberRepository.save(createMember); // 저장

        System.out.println(
                memberRepository.findByAgeNative(18) // 네이티브 쿼리로 조회
        );
    }

    // 예제 9: 다대일 단방향 매핑에서 연관 객체 조회 흐름을 확인
    private void mappingManyToOne() { // 단방향 다대일 예제
        tx.begin(); // 트랜잭션 시작
        Member member = new Member(); // 회원 엔티티 생성
        member.setEmail("lucky@gmail.com"); // 이메일 설정
        member.setName("김러키"); // 이름 설정
        member.setAge(8); // 나이 설정(영속화 안 됨)

        em.persist(member); // 회원 영속화

        Order order = new Order(); // 주문 엔티티 생성
        order.setMember(member); // 주문에 회원 설정
        em.persist(order); // 주문 영속화

        tx.commit(); // 트랜잭션 커밋

        Order findOrder = em.find(Order.class, 1L); // 주문 조회
        System.out.println(findOrder.getMember().getName()); // 주문에 연결된 회원 이름 출력
    }

    // 예제 10: 양방향 연관관계에서 두 객체의 연결을 맞추는 흐름을 확인
    private void mappingManyToOneBinaryDirection() { // 양방향 연관관계 예제
        tx.begin(); // 트랜잭션 시작
        Member member = new Member(); // 회원 엔티티 생성
        member.setEmail("lucky@gmail.com"); // 이메일 설정
        member.setName("김러키"); // 이름 설정
        member.setAge(8); // 나이 설정(영속화 안 됨)

        Order order = new Order(); // 주문 엔티티 생성
//        order.addMember(member); // 주문 -> 회원 연관관계 편의 메서드 사용
        order.setMember(member); // 주문에 회원 직접 설정
//        member.getOrders().add(order); // 회원 컬렉션에 주문 추가(편의 메서드 없이)
        em.persist(member); // 회원 영속화
        em.persist(order); // 주문 영속화

        tx.commit(); // 트랜잭션 커밋

        Member findMember = em.find(Member.class, 1L); // 회원 조회
        System.out.println(findMember.getOrders().size()); // 회원의 주문 개수 출력
    }
}
