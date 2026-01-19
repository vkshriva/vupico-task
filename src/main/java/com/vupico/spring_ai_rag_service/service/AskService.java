package com.vupico.spring_ai_rag_service.service;

import com.vupico.spring_ai_rag_service.exception.ServiceException;
import jakarta.annotation.PostConstruct;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AskService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;
    @Value("classpath:prompt/ask_rag_prompt.st")
    private Resource ragTemplate;
    private PromptTemplate promptTemplate;



    public AskService(
                      VectorStore vectorStore,
                      ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
        this.vectorStore = vectorStore;

    }

    @PostConstruct
    void init() {
        try {
            this.promptTemplate = new PromptTemplate(ragTemplate);
        } catch (Exception ex) {
            throw new ServiceException("Failed to initialize RAG prompt template", ex);
        }
    }

    public String ask(String question) {
        validateQuestion(question);

        try {
            List<Document> documents = searchDocuments(question);
            if (documents.isEmpty()) {
                return "I’m sorry, I could not find relevant information in the provided documents.";
            }

            String context = buildContext(documents);
            Map<String, Object> variables = buildVariables(context, question);
            Prompt prompt = createPrompt(variables);

            return callChat(prompt);
        } catch (ServiceException se) {
            throw se;
        } catch (Exception ex) {
            throw new ServiceException("Failed to process ask request", ex);
        }
    }

    private void validateQuestion(String question) {
        if (question == null || question.trim().isEmpty()) {
            throw new IllegalArgumentException("Question must not be empty");
        }
    }

    private List<Document> searchDocuments(String question) {
        return vectorStore.similaritySearch(
                SearchRequest.builder().query(question).build()
        );
    }

    private String buildContext(List<Document> documents) {
        return  documents.stream()
                .map(Document::getFormattedContent)
                .collect(Collectors.joining("\n\n"));
    }

    private Map<String, Object> buildVariables(String context, String question) {
        return Map.of(
                "context", context,
                "question", question
        );
    }

    private Prompt createPrompt(Map<String, Object> variables) {
        return promptTemplate.create(variables);
    }

    private String callChat(Prompt prompt) {
        return chatClient.prompt(prompt).call().content();
    }

}
