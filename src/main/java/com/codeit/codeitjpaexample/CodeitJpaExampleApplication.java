package com.codeit.codeitjpaexample; // 패키지 선언: 이 클래스의 네임스페이스

import org.springframework.boot.SpringApplication; // 스프링 부트 애플리케이션 실행 유틸리티
import org.springframework.boot.autoconfigure.SpringBootApplication; // 자동 설정 + 컴포넌트 스캔 활성화

@SpringBootApplication // 스프링 부트 시작점임을 표시
public class CodeitJpaExampleApplication { // 애플리케이션 메인 클래스

    public static void main(String[] args) { // JVM이 가장 먼저 실행하는 메서드
        SpringApplication.run(CodeitJpaExampleApplication.class, args); // 스프링 컨테이너를 띄워 앱 실행
    }

}
