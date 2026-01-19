package com.vupico.spring_ai_rag_service.service.handler;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DocumentHandlerResolver {
    private final List<DocumentHandler> handlers;

    public DocumentHandlerResolver(List<DocumentHandler> handlers) {
        this.handlers = handlers;
    }

    public DocumentHandler resolve(String fileName ) {
        return handlers.stream()
                .filter(h -> h.supports(fileName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No handler for resource: " + fileName));
    }
}