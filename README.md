# Spring Boot Structured Logging Playground

이 프로젝트는 Spring Boot 3.4+의 structured logging 기능을 종합적으로 테스트하고 실제 프로덕션에서 사용할 로깅 패턴을 정립하는 프로젝트입니다.

## 목적
- Spring Boot 3.4+ structured logging API 테스트
- 다양한 로깅 시나리오 실험 (동기/비동기, 에러 처리, 트레이싱)
- 프로덕션 환경에서 사용할 최적의 로깅 패턴 정립
- 로그 구조화, 성능, 가독성 최적화

## 기능
- REST API를 통한 복합 서비스 호출 플로우
- 동기/비동기 서비스 로깅 패턴
- Structured logging with key-value pairs
- Error handling and logging
- Distributed tracing support

## 실행
```bash
./gradlew bootRun
curl http://localhost:8080/api/process/user123
```
