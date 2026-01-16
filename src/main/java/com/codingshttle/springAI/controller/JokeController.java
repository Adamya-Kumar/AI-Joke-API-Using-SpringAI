package com.codingshttle.springAI.controller;

import com.codingshttle.springAI.dto.Joke;
import com.codingshttle.springAI.service.AIJokeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class JokeController {
    private final AIJokeService aiJokeService;

    @GetMapping("/api/joke")
    public Joke getJoke(@RequestBody Joke joke){
            return aiJokeService.getJoke(joke);
    }
}
