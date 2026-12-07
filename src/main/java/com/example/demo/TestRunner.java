package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import com.example.demo.service.DocumentService;
import org.springframework.stereotype.Component;

@Component
public class TestRunner implements CommandLineRunner {

    private final DocumentService documentService;

    public TestRunner (DocumentService documentService) {
        this.documentService =documentService;
    }


    @Override
    public void run(String... args){
        documentService.saveSampleDocuments();
        documentService.searchDocuments(
                "what is the capital of Japan?"
        );
    }


}
