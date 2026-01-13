package com.codingshttle.springAI;

import com.codingshttle.springAI.service.AIService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AIServiceTest {
    @Autowired
    private AIService aiService;

    @Test
    public void testGetJoke(){
        System.out.println(aiService.getJoke("progammer"));
    }
}
