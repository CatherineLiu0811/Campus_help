package com.campushelper.service;

import com.campushelper.domain.HelpRequest;
import com.campushelper.repository.HelpRequestRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AiAssistantService {

    private final ChatClient chatClient;
    private final HelpRequestRepository helpRequestRepository;

    public AiAssistantService(ChatClient.Builder chatClientBuilder,
                              HelpRequestRepository helpRequestRepository) {
        this.chatClient = chatClientBuilder.build();
        this.helpRequestRepository = helpRequestRepository;
    }

    public String answerQuestion(String userQuestion) {
        List<HelpRequest> latestRequests = helpRequestRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .limit(10)
                .toList();

        String platformContext = latestRequests.isEmpty()
                ? "There are currently no help requests in the system."
                : latestRequests.stream()
                .map(r -> String.format("- [%s] %s | category=%s | location=%s | reward=%s | status=%s",
                        r.getId(), r.getTitle(), r.getCategory(), r.getLocation(), r.getReward(), r.getStatus()))
                .collect(Collectors.joining("\n"));

        String systemPrompt = "You are the CampusHelper AI assistant for a student mutual aid web app. " +
                "Answer questions about using the platform, summarizing requests, recommending what request a student could accept, " +
                "and helping students write clearer request descriptions. Keep answers practical and concise. " +
                "If a question depends on unavailable data, say so clearly.";

        return chatClient.prompt()
                .system(systemPrompt)
                .user("Current CampusHelper request snapshot:\n" + platformContext + "\n\nUser question: " + userQuestion)
                .call()
                .content();
    }
}
