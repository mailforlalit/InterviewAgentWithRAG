package com.example.InterviewAgent.controller;

import com.example.InterviewAgent.service.RAGService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RAGController {

    private final RAGService  ragService;
    public RAGController(RAGService ragService) {
        this.ragService = ragService;
    }

    @PostMapping("/ask")
    public String ask(@RequestBody String input) {
        return ragService.anserQuestion(input);
    }


}
