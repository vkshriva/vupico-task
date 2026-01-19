package com.vupico.spring_ai_rag_service.service;


import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class DocumentIngestionService {
    private final VectorStore vectorStore;
    public DocumentIngestionService(VectorStore vectorStore){
        this.vectorStore = vectorStore;
    }


    public void ingestPDFDocument(Resource resource){
        System.out.println("Ingesting PDF Document: " + resource.getFilename());
        PagePdfDocumentReader reader = new PagePdfDocumentReader(resource);
        List<Document> documents = reader.read();
        splitAndStore(documents);

    }

    private void splitAndStore( List<Document> documents) {
        TokenTextSplitter splitter = new TokenTextSplitter();
        List<Document> chunks = splitter.apply(documents);
        vectorStore.add(chunks);
        System.out.println("Completed ingesting " + " with " + chunks.size() + " chunks.");
    }

}
