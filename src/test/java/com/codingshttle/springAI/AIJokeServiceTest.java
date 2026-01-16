package com.codingshttle.springAI;

import com.codingshttle.springAI.service.AIJokeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AIJokeServiceTest {
    @Autowired
    private AIJokeService aiJokeService;

    @Test
    public void testGetJoke(){
        System.out.println(aiJokeService.getJoke("progammer"));
    }
}
