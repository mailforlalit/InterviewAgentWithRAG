package com.example.InterviewAgent.service;

import com.example.InterviewAgent.dto.InterviewDocument;
import com.example.InterviewAgent.entity.InterviewVectorEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RAGService {

    private final EmbeddingService embeddingService;
    private final RetrievalService retrievalService;
    private final LLMService llmService;

    public RAGService(EmbeddingService embeddingService, RetrievalService retrievalService, LLMService llmService) {
        this.embeddingService = embeddingService;
        this.retrievalService = retrievalService;
        this.llmService = llmService;
    }

    public String anserQuestion(String input) {
        String queryEmbedding = embeddingService.generateString(input);
        List<InterviewVectorEntity> relevantDocs = retrievalService.retrieveRelevantDocs(queryEmbedding, 5);
        if (relevantDocs.isEmpty()) {
            return "No relevant docs found in knowledge base";
        }

        StringBuilder context = new StringBuilder();
        for (var doc : relevantDocs) {
            context.append(doc.getContent()).append("\n");
        }

        String prompt = "Answer the following question on the provided context :" +
                "\n\n Context \n " + context.toString() + " \n Question \n" + input;
        return llmService.getResponse(prompt);
    }
}
