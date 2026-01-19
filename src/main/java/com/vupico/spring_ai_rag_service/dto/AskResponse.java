package com.vupico.spring_ai_rag_service.dto;

    public class AskResponse {

        private String answer;

        public AskResponse(String answer) {
            this.answer = answer;
        }

        public String getAnswer() {
            return answer;
        }
    }

