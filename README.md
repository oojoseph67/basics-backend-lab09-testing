# Laboratory Work 9 — Unit and Integration Tests

Task API (Ktor + in-memory repository) with unit tests (MockK), integration tests (Ktor `testApplication`) and JaCoCo coverage.

## Tests
- `src/test/kotlin/com/example/services/TaskServiceTest.kt` — 7 unit tests using MockK
- `src/test/kotlin/com/example/routes/TaskRoutesTest.kt` — 5 integration tests covering routing, validation, 404 and full CRUD lifecycle

## Run tests and coverage
```bash
./gradlew clean test jacocoTestReport --console=plain
```
Coverage report: `build/reports/jacoco/test/html/index.html` (also CSV/XML in the same folder).

## Application
`com.example.ApplicationKt` serves the same task API on port 8080 (`./gradlew run`).
