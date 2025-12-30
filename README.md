# todo_backend

간단한 TODO 관리용 스프링부트 백엔드입니다. PostgreSQL + JPA를 사용하며 기본 CRUD API를 제공합니다.

## 기술 스택
- Java 17
- Spring Boot (WebMVC, Data JPA)
- PostgreSQL
- Gradle

## 실행 전 준비
- JDK 17 설치
- PostgreSQL 실행 (로컬 또는 Docker)

## 환경 변수
`src/main/resources/application.yml` 기본값을 사용하며 필요 시 환경 변수로 덮어쓸 수 있습니다.

```
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/todo_db
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=1234
```

## 로컬 실행 (Gradle)
```
./gradlew bootRun
```

## Docker 실행
```
docker compose up --build
```

## API
기본 주소: `http://localhost:8080`

### 1) 할일 생성
`POST /api/todo`
```
{
  "content": "책 읽기",
  "priority": 2,
  "done": false
}
```

### 2) 할일 목록 조회
`GET /api/todo`

응답 예시:
```
[
  {
    "id": 1,
    "content": "책 읽기",
    "priority": 2,
    "done": false
  }
]
```

### 3) 할일 수정
`PATCH /api/todo/{id}`
```
{
  "content": "책 읽기(수정)",
  "priority": 1,
  "done": true
}
```

### 4) 할일 삭제
`DELETE /api/todo/{id}`

## CORS
`http://localhost:3000`에서의 접근을 허용합니다. 필요 시 `src/main/java/org/example/todo_backend/config/WebConfig.java`에서 변경하세요.

## 테스트
```
./gradlew test
```
