package com.enterprisecodelabs.demo.ai.assistant.controller;

import com.enterprisecodelabs.demo.ai.assistant.dto.IngestResponse;
import com.enterprisecodelabs.demo.ai.assistant.service.DocumentIngestionService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/ai/docs/")
public class DocumentIngestionController {

    private final DocumentIngestionService documentIngestionService;

    public DocumentIngestionController(DocumentIngestionService documentIngestionService) {
        this.documentIngestionService = documentIngestionService;
    }

    @PostMapping(value = "/ingest", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<IngestResponse> ingestFile(@RequestParam("file") MultipartFile file){

        if(file.isEmpty()){
            return ResponseEntity.badRequest().body( new IngestResponse(file.getOriginalFilename(), 0, "File is empty."));
        }

        try{
            int chunkCount = documentIngestionService.ingestFile(file.getResource());
            return ResponseEntity.ok( new IngestResponse(file.getOriginalFilename(), chunkCount, "File ingested successfully."));
        }catch (Exception exception){
            return ResponseEntity.internalServerError().body(new IngestResponse(file.getOriginalFilename(), 0, "File ingestion failed - " + exception.getMessage()));
        }
    }
}
