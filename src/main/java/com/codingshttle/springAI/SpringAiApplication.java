package com.codingshttle.springAI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class SpringAiApplication {

    public static void main(String[] args) {
        // This forces the app to use UTC regardless of the OS timezone
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        SpringApplication.run(SpringAiApplication.class, args);
    }

}
