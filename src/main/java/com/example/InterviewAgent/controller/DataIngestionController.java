package com.example.InterviewAgent.controller;


import com.example.InterviewAgent.dto.InterviewDocument;
import com.example.InterviewAgent.entity.InterviewVectorEntity;
import com.example.InterviewAgent.service.IngestionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DataIngestionController {

    private final IngestionService service;
    public DataIngestionController(IngestionService service) {
        this.service = service;
    }

    @PostMapping("/ingest")
    public String ingest(@RequestBody InterviewDocument doc) {
        service.ingest(doc);
        return "Data ingestion Successful.";
    }

    @GetMapping("/vectors")
    public List<InterviewVectorEntity> retrieveAllDocs() {
        return service.retrieveAllDocs();
    }

}
