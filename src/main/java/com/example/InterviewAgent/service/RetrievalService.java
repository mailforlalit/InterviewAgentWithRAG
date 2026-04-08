package com.example.InterviewAgent.service;

import com.example.InterviewAgent.entity.InterviewVectorEntity;
import com.example.InterviewAgent.repository.InterviewVectorRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class RetrievalService {

    private final InterviewVectorRepository repository;
    public RetrievalService(InterviewVectorRepository repository) {
        this.repository = repository;
    }

    public List<InterviewVectorEntity> retrieveRelevantDocs(String queryEmbedding, int topK) {

        try {
            System.out.println("Querying top " + topK + " similar documents");
            List<InterviewVectorEntity> data = repository.findTopK(queryEmbedding, topK);
            return data;
        } catch (Exception ex) {
            ex.printStackTrace();
            System.err.println("Query failed for embedding: " + queryEmbedding);
            return Collections.emptyList();
        }
    }

}
