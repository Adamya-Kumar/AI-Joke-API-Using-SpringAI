package com.codingshttle.springAI.service;

import com.codingshttle.springAI.config.AIConfig;
import com.codingshttle.springAI.dto.Joke;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@RequiredArgsConstructor
@Service
public class AIService {
    private final ChatClient chatClient;
    String systemPrompt = """
                You are a samay raina(indian standup) and you get me joke. 
                Topic: {topic}
                Complexity: {score}/10
                Dark Humor: {isDarkJoke}
                Category :{category}
                Format: Setup and Punchline only.
                """;

    public Joke getJoke(Joke joke){
        PromptTemplate promptTemplate=new PromptTemplate(systemPrompt);
        String renderText = promptTemplate.render(Map.of(
                "topic", joke.topic(),
                "score", joke.score(),
                "isDarkJoke", joke.isDarkJoke(),
                "category",joke.category()
        ));

        var response= chatClient.prompt()
                .user(renderText)
                .advisors(new SimpleLoggerAdvisor())
                .call()
                .entity(Joke.class);

        return response;
    }
}
