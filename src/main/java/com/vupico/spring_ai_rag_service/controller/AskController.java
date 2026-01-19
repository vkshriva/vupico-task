package com.vupico.spring_ai_rag_service.controller;

import com.vupico.spring_ai_rag_service.dto.AskRequest;
import com.vupico.spring_ai_rag_service.dto.AskResponse;
import com.vupico.spring_ai_rag_service.exception.ServiceException;
import com.vupico.spring_ai_rag_service.service.AskService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AskController {
    private static final Logger log = LoggerFactory.getLogger(AskController.class);
    private final AskService askService;

    public AskController(AskService askService) {
        this.askService = askService;
    }

    @PostMapping("/ask")
    public ResponseEntity<AskResponse> ask(@RequestBody @Valid AskRequest askRequest) {
    try {
      String answer = askService.ask(askRequest.getQuestion());
      return ResponseEntity.ok(new AskResponse(answer));
            }
        catch (ServiceException se) {
                throw se;
            } catch (Exception ex) {
                log.error("Failed to process ask request for question=\"{}\"", askRequest.getQuestion(), ex);
                throw new ServiceException("Failed to process request", ex);
            }
    }
}
