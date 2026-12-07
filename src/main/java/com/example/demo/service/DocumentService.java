package com.example.demo.service;

import com.example.demo.service.DocumentService;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class DocumentService {

    private final VectorStore vectorStore;

    public DocumentService(VectorStore vectorStore){
        this.vectorStore = vectorStore;

    }

    public void saveFistDocument(){
        String content = """
                Spring Boot is a Java framework that simplifies
                the development of production-ready applications.
                It provides auto-configuration, dependency injection
                and embedded servers.
                """;

        Document document = new Document(content);
        vectorStore.add(List.of(document));

        System.out.print("Document added to postgresql by pgvector successfully");
    }



}
