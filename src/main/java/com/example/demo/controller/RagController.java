package com.example.demo.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.DocumentService;

@RestController
@RequestMapping("/api/rag")
public class RagController {

    private final DocumentService documentService;

    public RagController(DocumentService documentService) {
        this.documentService = documentService;
    }

    public record SearchResult(String text, Double score, Map<String, Object> metadata) {
    }

    @GetMapping("/search")
    public List<SearchResult> search(@RequestParam String query) {
        return documentService.searchDocuments(query)
                .stream()
                .map(doc -> new SearchResult(doc.getText(), doc.getScore(), doc.getMetadata()))
                .toList();
    }

}
