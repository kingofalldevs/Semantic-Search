package com.example.demo.service;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class DocumentService {

    private final VectorStore vectorStore;

    public DocumentService(VectorStore vectorStore){
        this.vectorStore = vectorStore;
    }

    public void saveFistDocument(){
        String content = """
                PostgreSQL is a powerful relational database that supports
                extensions like pgvector, enabling developers to store and
                search high-dimensional vector embeddings.
                """;

        Document document = new Document(content);
        vectorStore.add(List.of(document));

        System.out.print("Document added to postgresql by pgvector successfully");
    }

    public void saveSampleDocuments() {
        List<Document> documents = List.of(
                        "Spring Security protects applications with authentication and authorization.",
                        "Spring Data JPA reduces boilerplate code for database access using repositories.",
                        "Spring AI connects Java applications to chat models, embedding models and vector stores.",
                        "LangChain4j is a Java library for building applications powered by large language models.",
                        "An embedding is a list of numbers that represents the meaning of a piece of text.",
                        "Cosine similarity compares the direction of two vectors to measure how alike they are.",
                        "Chunking splits long documents into smaller passages before they are embedded.",
                        "An HNSW index speeds up approximate nearest neighbour search over vectors.",
                        "Docker packages an application and its dependencies into a portable container.",
                        "Kubernetes deploys, scales and manages containers across a cluster of machines.",
                        "Git is a version control system that tracks changes to source code.",
                        "A REST API exposes resources over HTTP using methods such as GET and POST.",
                        "JSON Web Tokens carry signed claims that a server can verify on each request.",
                        "Redis is an in-memory data store often used for caching.",
                        "Apache Kafka is a distributed platform for publishing and consuming streams of events.",
                        "JUnit is a framework for writing and running automated tests in Java.",
                        "React is a JavaScript library for building user interfaces from components.",
                        "Accra is the capital city of Ghana and lies on the Atlantic coast.",
                        "Jollof rice is cooked in a seasoned tomato sauce and is popular in West Africa.",
                        "Photosynthesis is the process plants use to turn light energy into chemical energy."
                ).stream()
                // Same text gives the same ID, so reruns don't create duplicates
                .map(text -> new Document(
                        UUID.nameUUIDFromBytes(text.getBytes(StandardCharsets.UTF_8)).toString(),
                        text,
                        Map.of()))
                .toList();

        vectorStore.add(documents);

        System.out.println("Added " + documents.size() + " documents");
    }

    public List<Document> searchDocuments(String query) {
        return vectorStore.similaritySearch(
                SearchRequest.builder()
                        .query(query)
                        .topK(10)
                        .build());
    }

}