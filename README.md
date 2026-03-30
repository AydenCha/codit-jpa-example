**Overview**
이 레포지토리는 JPA의 핵심 개념(영속성 컨텍스트, 트랜잭션, 변경 감지, 연관관계, JPQL/네이티브 쿼리 등)을 실습으로 복습하기 위한 예제입니다.

읽는 순서
1. 이 README 전체를 빠르게 1회 읽기
2. `src/main/resources/application.yml`에서 DB 설정 확인
3. 아래 “학습 순서”에 따라 코드 읽기와 실행 진행

학습 전에 꼭 확인할 것
1. Java 17이 필요합니다.
2. 기본 설정은 PostgreSQL입니다. 로컬 DB 정보가 없으면 H2로 바꿔 실행하세요.
3. `spring.jpa.hibernate.ddl-auto`가 `none`이라면 테이블을 직접 만들어야 합니다. 편하게 하려면 `create` 또는 `update`로 바꾸는 것이 좋습니다.

**Setup**
PostgreSQL로 실행하는 경우
1. `src/main/resources/application.yml`에서 datasource 정보를 실제 로컬 환경에 맞게 수정합니다.
2. DB에 테이블이 없다면 직접 생성하거나 `ddl-auto`를 `create` 또는 `update`로 변경합니다.

H2(in-memory)로 실행하는 경우
1. `src/main/resources/application.yml`에서 PostgreSQL 설정을 주석 처리하고 H2 설정을 활성화합니다.
2. `spring.jpa.hibernate.ddl-auto`를 `create`로 바꾸면 시작 시 테이블이 자동 생성됩니다.

추천 설정(처음 실행용)
1. `spring.jpa.hibernate.ddl-auto: create`
2. `spring.jpa.show-sql: true`

**Run**
애플리케이션 실행
1. `./gradlew bootRun`
2. 콘솔에 SQL 로그가 출력되는지 확인

**Learning Order**
아래 순서대로 코드를 읽고 실행하면, 개념이 단계적으로 연결됩니다.

Step 1. 프로젝트 진입점 확인
1. 파일: `src/main/java/com/codeit/codeitjpaexample/CodeitJpaExampleApplication.java`
2. 이해해야 할 개념: 스프링 부트 애플리케이션 시작 구조, `main`에서 컨테이너가 생성되는 흐름

Step 2. 엔티티 기본 구조 이해
1. 파일: `src/main/java/com/codeit/codeitjpaexample/entity/Member.java`
2. 파일: `src/main/java/com/codeit/codeitjpaexample/entity/Order.java`
3. 파일: `src/main/java/com/codeit/codeitjpaexample/entity/Coffee.java`
4. 이해해야 할 개념: `@Entity`, `@Id`, `@GeneratedValue`, `@Column`, `@Transient`, 기본 생성자 필요 이유, 날짜/시간 필드 초기화

Step 3. 영속성 컨텍스트와 트랜잭션 흐름 이해
1. 파일: `src/main/java/com/codeit/codeitjpaexample/config/JpaBasicConfig.java`
2. 이 파일에서 `testJpaBasicRunner()`가 애플리케이션 시작 시 예제 메서드를 실행합니다.
3. 실행 순서와 개념 정리
4. `example01()`은 persist 후 find를 통해 영속화 흐름을 확인합니다.
5. `example02()`는 커밋 이후 조회와 존재하지 않는 ID의 null 확인을 합니다.
6. `example03()`은 한 트랜잭션에서 여러 엔티티 저장을 확인합니다.
7. `example04()`는 변경 감지(Dirty Checking)로 update가 자동 반영되는지 확인합니다.
8. `example05()`는 remove로 삭제 흐름을 확인합니다.

Step 4. Spring Data JPA 기본 리포지토리 이해
1. 파일: `src/main/java/com/codeit/codeitjpaexample/repository/MemberRepository.java`
2. 실행 예제: `example06()`
3. 이해해야 할 개념: `JpaRepository` 기본 제공 메서드, `save`, `findById`, `findByEmail` 흐름

Step 5. JPQL과 네이티브 쿼리 이해
1. 파일: `src/main/java/com/codeit/codeitjpaexample/repository/MemberRepository.java`
2. 실행 예제: `example07()`, `example08()`
3. 이해해야 할 개념: JPQL과 SQL의 차이, `@Query` 사용법, 네이티브 쿼리는 실제 DB 컬럼이 존재해야 동작

Step 6. 연관관계 매핑 이해
1. 파일: `src/main/java/com/codeit/codeitjpaexample/entity/Member.java`
2. 파일: `src/main/java/com/codeit/codeitjpaexample/entity/Order.java`
3. 실행 예제: `mappingManyToOne()`, `mappingManyToOneBinaryDirection()`
4. 이해해야 할 개념: 다대일과 일대다, 단방향 vs 양방향, 연관관계 편의 메서드의 필요성

Step 7. 서비스/컨트롤러 흐름 이해(선택)
1. 파일: `src/main/java/com/codeit/codeitjpaexample/service/MemberService.java`
2. 파일: `src/main/java/com/codeit/codeitjpaexample/controller/MemberController.java`
3. 이해해야 할 개념: 계층 구조(Controller → Service → Repository), API 요청이 저장/조회로 연결되는 흐름

**Tips**
1. 모든 예제를 한 번에 실행하면 데이터가 많이 쌓일 수 있습니다. 추천은 `JpaBasicConfig`의 예제 메서드를 하나씩 실행하고 결과를 확인하는 방식입니다.
2. `show-sql`을 켜고 SQL을 관찰하면 JPA 동작을 더 잘 이해할 수 있습니다.
3. 동일한 엔티티를 여러 번 저장하면 PK가 증가하므로 조회 ID에 주의하세요.

**Checklist**
1. 영속성 컨텍스트가 무엇인지 설명할 수 있는가?
2. 트랜잭션의 시작과 커밋이 어떤 의미인지 말할 수 있는가?
3. 변경 감지(Dirty Checking)가 동작하는 이유를 설명할 수 있는가?
4. 단방향/양방향 연관관계 차이를 설명할 수 있는가?
5. JPQL과 네이티브 쿼리의 차이를 설명할 수 있는가?