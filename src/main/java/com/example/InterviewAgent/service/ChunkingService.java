package com.example.InterviewAgent.service;


import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChunkingService {

    public List<String> chunkText(String text) {
        List<String> list = new ArrayList<>();

        for (int i = 0; i < text.length(); i += 500) {
            list.add(text.substring(i, Math.min(text.length(), i + 500)));
        }
        return list;
    }
}
