# 1. 자바 실행 환경 선택
FROM amazoncorretto:17-alpine

# 2. 빌드된 jar 파일을 컨테이너 내부로 복사 (이름은 프로젝트에 맞게 수정)
ARG JAR_FILE=build/libs/*.jar
COPY ${JAR_FILE} app.jar

# 3. 앱 실행
ENTRYPOINT ["java", "-jar", "/app.jar"]