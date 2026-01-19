package com.vupico.spring_ai_rag_service.dto;

import jakarta.validation.constraints.NotBlank;

public class AskRequest {
    @NotBlank(message = "Question must not be empty")
    private String question;

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }
}
