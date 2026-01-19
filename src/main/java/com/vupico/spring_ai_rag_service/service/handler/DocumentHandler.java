package com.vupico.spring_ai_rag_service.service.handler;

import org.springframework.core.io.Resource;

public interface DocumentHandler {
    boolean supports(String fileName);
    void handle(Resource resource);
}
