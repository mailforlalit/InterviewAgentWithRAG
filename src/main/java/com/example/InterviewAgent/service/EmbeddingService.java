package com.example.InterviewAgent.service;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.stereotype.Service;

@Service
public class EmbeddingService {

    private final EmbeddingModel model;

    public EmbeddingService(EmbeddingModel m) {
        this.model = m;
    }

    public String generateString(String text) {
        System.out.println("Generating embedding for text: " + text);
        float[] embedding = model.embed(text);

        // Convert float[] to pgvector literal string like "[0.12,-0.45,0.78,...]"
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < embedding.length; i++) {
            if (i > 0)
                sb.append(",");
            sb.append(embedding[i]);
        }
        sb.append("]");
        String data = sb.toString();

        return data;

    }

    public float[] generateFloat(String text) {
        return model.embed(text);
    }


}
