Brief: README with steps to build/run the Spring Boot project on macOS and note that `OPENAI_API_KEY` must be set in the environment.

```markdown
# spring-ai-rag-service

Simple Spring Boot service to ingest documents and answer questions using OpenAI (via Spring AI).

## Prerequisites
- Java JDK 17+ installed
- Maven 3.6+
- macOS (project tested on macOS)
- An OpenAI API key

## Environment
Set the OpenAI API key as an environment variable named `OPENAI_API_KEY`.

```

In IntelliJ: set `OPENAI_API_KEY` in the Run/Debug configuration Environment variables.

## Project layout (important files)
- `src/main/resources/application.properties` — reads `spring.ai.openai.api-key=${OPENAI_API_KEY}`
- `src/main/resources/rag/` — place PDFs to ingest on startup (the runner uses `classpath*:rag/*.pdf`)
- `src/main/java/...` — Java sources (controllers, handlers, services)

## Build
From project root:
```bash
mvn clean package
```

## Run (Maven)
Ensure `OPENAI_API_KEY` is exported, then:
```bash
mvn spring-boot:run
```

Or run the generated jar:
```bash
java -jar target/spring-ai-rag-service-<version>.jar
```

## Run in IntelliJ
1. Open project in IntelliJ IDEA.
2. Configure a Run configuration for the `main` application class.
3. Add `OPENAI_API_KEY` to Environment variables for the run configuration.
4. Run the application.

## How ingestion works
- On startup the runner scans `classpath*:rag/*.pdf` and delegates each file to the appropriate handler (PDF handler exists).
- To add other formats (e.g., text), add a handler component that implements the `DocumentHandler` contract.

## API
POST `/api/ask`
- Request JSON:
```json
{ "question": "What is X?" }
```
- Response: JSON with the answer.
- Validation: `question` is `@NotBlank` — blank requests return HTTP 400.

Example curl:
```bash
curl -X POST http://localhost:8080/api/ask \
  -H "Content-Type: application/json" \
  -d '{"question":"What is Spring AI?"}'
```

## Configuration
You can override properties in `src/main/resources/application.properties` or via environment or `-D` JVM args. Relevant properties:
- `spring.ai.openai.api-key` — read from `OPENAI_API_KEY`
- (ingestion) `rag.document.filename` — if used; by default the runner looks in `classpath*:rag/*.pdf`

## Dependencies
Make sure the project includes validation support, e.g.:
```xml
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

## Troubleshooting
- If ingestion does not find files, place PDFs in `src/main/resources/rag/`.
- If the OpenAI call fails, confirm `OPENAI_API_KEY` is set and valid.
- Check logs for details on startup ingestion and service errors.

```