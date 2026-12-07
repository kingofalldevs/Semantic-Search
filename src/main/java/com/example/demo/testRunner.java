package com.example.demo;

import com.example.demo.service.DocumentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class testRunner implements CommandLineRunner {

    private final DocumentService documentService;

    public testRunner(DocumentService documentService) {
        this.documentService = documentService;
    }

    @Override
    public void run(String... args) {
        System.out.println(documentService.testConnection());
    }
}
