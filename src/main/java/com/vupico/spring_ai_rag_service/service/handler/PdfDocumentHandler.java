package com.vupico.spring_ai_rag_service.service.handler;

import com.vupico.spring_ai_rag_service.service.DocumentIngestionService;

import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

@Component
public class PdfDocumentHandler implements DocumentHandler{
    private final DocumentIngestionService ingestionService;

    public PdfDocumentHandler(DocumentIngestionService ingestionService) {
        this.ingestionService = ingestionService;
    }

    @Override
    public boolean supports(String fileName) {
        return fileName != null && fileName.toLowerCase().endsWith(".pdf");
    }

    @Override
    public void handle(Resource resource) {
        ingestionService.ingestPDFDocument(resource);
    }

}
