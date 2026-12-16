# gifticon

## 실행 방법

1. `.env.example`을 참고해 `.env`를 만들고 값을 채운다.
2. 로컬 Postgres 실행 (`spring-boot-docker-compose` 의존성이 `bootRun` 시 자동으로 띄워주므로 수동 실행은 선택):
   ```
   docker compose up -d
   ```
3. 애플리케이션 실행:
   ```
   ./gradlew bootRun
   ```

## 테스트

```
./gradlew test
```

- 단위 테스트는 바로 실행된다.
- `GifticonApplicationTests`는 Testcontainers로 Postgres를 띄우므로 로컬에 Docker가 필요하다.

## 프로필

- `local` (기본값): `localhost:5432` Postgres 사용
- `prod`: `.env`의 `DB_URL`로 접속 — `--spring.profiles.active=prod`로 실행
