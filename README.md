# Spring RAG Example

A Spring Boot application demonstrating a Retrieval-Augmented Generation (RAG) pipeline built with **Spring AI**, **PostgreSQL + pgvector**, and **Google GenAI** embeddings.

It seeds a small set of sample documents, stores their embeddings in a pgvector-backed vector store, and exposes a REST endpoint to run similarity search over them.

## Tech Stack

- **Java 17** / **Spring Boot**
- **Spring AI** — vector store abstraction and embedding model integration
- **PostgreSQL + pgvector** — vector storage and similarity search
- **Google GenAI** (`gemini-embedding-001`) — text embeddings (384 dimensions)
- **DeepSeek** — chat model (configured, via Spring AI)
- **Docker** — containerized deployment (Render-ready)

## How It Works

1. On startup, `TestRunner` seeds a list of sample documents (via `DocumentService.saveSampleDocuments()`).
2. Each document is embedded by the Google GenAI embedding model and stored in the pgvector `vector_store_gemini` table.
3. `GET /api/rag/search?query=...` embeds the query and returns the top-10 most similar documents with text, similarity score, and metadata.

## Prerequisites

- JDK 17
- Maven (or use the included `./mvnw` wrapper)
- A PostgreSQL database with the **pgvector** extension enabled
- A Google GenAI API key (for embeddings)
- A DeepSeek API key (for the chat model)

## Configuration

Settings live in `src/main/resources/application.properties` and are driven by environment variables:

| Variable | Description | Default |
|----------|-------------|---------|
| `DB_URL` | JDBC URL for PostgreSQL | `jdbc:postgresql://localhost:5432/demo` |
| `DB_USER` | Database username | `apple` |
| `DB_PASSWORD` | Database password | *(empty)* |
| `GEMINI_API_KEY` | Google GenAI API key for embeddings | *(required)* |
| `DEEPSEEK_API_KEY` | DeepSeek API key for the chat model | *(required)* |
| `APP_USER` | Spring Security username | `admin` |
| `APP_PASSWORD` | Spring Security password | *(required)* |
| `PORT` | HTTP server port | `8080` |

Embedding and vector store dimensions are both set to **384**; the pgvector schema is auto-initialized on startup.

## Running Locally

Set the required environment variables, then:

```bash
./mvnw spring-boot:run
```

The app starts on `http://localhost:8080` (or `$PORT`).

## API

### Search

```http
GET /api/rag/search?query=what is pgvector
```

Example response:

```json
[
  {
    "text": "PostgreSQL is a powerful relational database that supports extensions like pgvector...",
    "score": 0.87,
    "metadata": {}
  }
]
```

> Endpoints are protected by Spring Security (HTTP Basic) using `APP_USER` / `APP_PASSWORD`.

## Running with Docker

```bash
docker build -t spring-rag-example .
docker run -p 8080:8080 \
  -e DB_URL="jdbc:postgresql://host:5432/demo" \
  -e DB_USER="postgres" \
  -e DB_PASSWORD="secret" \
  -e GEMINI_API_KEY="..." \
  -e DEEPSEEK_API_KEY="..." \
  -e APP_PASSWORD="changeme" \
  spring-rag-example
```

## Deploying to Render

1. Push this repository to GitHub.
2. In Render, create a **Web Service** from the repo; Render detects the `Dockerfile` automatically.
3. Add the environment variables listed above (at minimum `DB_URL`, `DB_USER`, `DB_PASSWORD`, `GEMINI_API_KEY`, `DEEPSEEK_API_KEY`, `APP_PASSWORD`).
4. Deploy. `PORT` is injected by Render and read automatically by the app.

> The target PostgreSQL instance must have the `pgvector` extension available.
