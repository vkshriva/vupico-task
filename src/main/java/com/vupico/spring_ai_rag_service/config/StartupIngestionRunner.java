package com.vupico.spring_ai_rag_service.config;

import com.vupico.spring_ai_rag_service.service.handler.DocumentHandlerResolver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;


@Component
public class StartupIngestionRunner implements ApplicationRunner {
    private static final Logger log = LoggerFactory.getLogger(StartupIngestionRunner.class);

    private final DocumentHandlerResolver handlerResolver;
    @Value("classpath*:rag/*.pdf")
    private Resource[] docResources;

    public StartupIngestionRunner(DocumentHandlerResolver handlerResolver) {
        this.handlerResolver = handlerResolver;
    }

  @Override
  public void run(ApplicationArguments args) {
    for (Resource documentResource : docResources) {
      try {
        if (!documentResource.exists()) {
          log.error(
              "Configured document does not exist on classpath: {}",
              documentResource.getDescription());
          continue;
        }

        String filename = documentResource.getFilename();
        log.info("Ingesting document on startup: {}", filename);

        handlerResolver.resolve(documentResource.getFilename()).handle(documentResource);

        log.info("Document ingestion completed for: {}", filename);
      } catch (Exception e) {
        log.error("Failed to ingest document on startup", e);
      }
    }
        }
}