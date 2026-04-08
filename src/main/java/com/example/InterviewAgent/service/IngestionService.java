package com.example.InterviewAgent.service;

import com.example.InterviewAgent.dto.InterviewDocument;
import com.example.InterviewAgent.entity.InterviewVectorEntity;
import com.example.InterviewAgent.repository.InterviewVectorRepository;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class IngestionService {

    private final ChunkingService c;
    private final EmbeddingService e;
    private final InterviewVectorRepository repo;

    public IngestionService(ChunkingService c, EmbeddingService e,
                            InterviewVectorRepository repo) {
        this.c = c;
        this.e = e;
        this.repo = repo;
    }

    public void ingest(InterviewDocument doc) {
        for (String chunk : c.chunkText(doc.getContent())) {
            float[] embedding = e.generateFloat(chunk);
            String embeddingStr = Arrays.toString(embedding);

            System.out.println("Saving to DB...");
            repo.insertWithEmbedding(chunk, embeddingStr, doc.getExperienceLevel(), doc.getTopic() );
        }

    }

    public List<InterviewVectorEntity> retrieveAllDocs() {
        return repo.findAll();
    }

}
