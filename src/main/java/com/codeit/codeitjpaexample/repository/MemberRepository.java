package com.codeit.codeitjpaexample.repository; // 패키지 선언: 리포지토리 계층

import com.codeit.codeitjpaexample.entity.Member; // 관리할 엔티티 타입
import org.springframework.data.jpa.repository.JpaRepository; // 기본 CRUD 제공 인터페이스
import org.springframework.data.jpa.repository.Query; // JPQL/네이티브 쿼리 작성용
import org.springframework.data.repository.query.Param; // 쿼리 파라미터 바인딩용
import org.springframework.stereotype.Repository; // 스프링 빈 표시(선택)

import java.util.List; // 목록 반환 타입
import java.util.Optional; // null 안전 조회 타입

// 회원(Member) 엔티티의 데이터 접근을 담당하는 리포지토리
public interface MemberRepository extends JpaRepository<Member, Long> { // Member 엔티티용 JPA 리포지토리
    // 이메일로 회원을 조회(Optional 반환)
    Optional<Member> findByEmail(String email);

    // 회원 id와 이메일을 동시에 조건으로 조회
    Member findByMemberIdAndEmail(Long id, String email);

    // 이름으로 회원을 조회(Optional 반환)
    Optional<Member> findByName(String name);

    // 이름으로 회원 검색(JPQL 사용)
    @Query("SELECT m FROM Member m WHERE m.name = :name") // JPQL로 이름 조건 지정
    List<Member> findByNameUsingJPQL(String name); // JPQL 결과를 리스트로 반환

    // 이메일로 회원 검색(JPQL 사용)
    @Query("SELECT m FROM Member m WHERE m.email=:email") // JPQL로 이메일 조건 지정
    Member findByEmailUsingJPQL(String email); // JPQL 결과를 단건으로 반환

    // 나이 기준으로 회원 검색(네이티브 SQL 사용)
    // 주의: 실제 DB 테이블에 age 컬럼이 있어야 동작함(@Transient이면 매핑되지 않음)
    @Query(value = "SELECT * FROM member WHERE member.age >= :age",
            nativeQuery = true) // DB 네이티브 SQL 사용
    List<Member> findByAgeNative(@Param("age") int age); // 나이 기준으로 네이티브 조회
}
