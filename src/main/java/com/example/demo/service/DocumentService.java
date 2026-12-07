package com.example.demo.service;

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
                PostgreSQL is a powerful relational database that supports
                extensions like pgvector, enabling developers to store and
                search high-dimensional vector embeddings.
                """;

        Document document = new Document(content);
        vectorStore.add(List.of(document));

        System.out.print("Document added to postgresql by pgvector successfully");
    }

    public void searchDocuments(String query) {

        List<Document> results =
                vectorStore.similaritySearch(query);
        System.out.println("query"+":"+query);

        for (Document document : results) {
            System.out.println("Content: " + document.getText());
            System.out.println("Score: " + document.getScore());
            System.out.println("--------------------");
        }
    }

}
