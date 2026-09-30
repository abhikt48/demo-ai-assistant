package com.enterprisecodelabs.demo.ai.assistant.service;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;
import org.springframework.core.io.Resource;

import java.util.List;

@Service
public class DocumentIngestionService {

    private final VectorStore vectorStore;

    public DocumentIngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public int ingestFile(Resource file){
        List<Document> docs = file.getFilename().endsWith("pdf")
                ? new PagePdfDocumentReader(file).get() : new TikaDocumentReader(file).get();

        TextSplitter splitter = TokenTextSplitter.builder()
                .withChunkSize(500)
                .withMinChunkSizeChars(200)
                .withMaxNumChunks(1000)
                .build();

        List<Document> chunks = splitter.apply(docs);
        vectorStore.add(chunks);  //Embedding docs via Ollama, Without AI

        return chunks.size();
    }
}
