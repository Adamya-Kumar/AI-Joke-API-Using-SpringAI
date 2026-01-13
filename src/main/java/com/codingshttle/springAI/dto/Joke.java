package com.codingshttle.springAI.dto;

public record Joke(String topic,
                   int score,
                   String category,
                   boolean isDarkJoke,
                   String content
) {
}
