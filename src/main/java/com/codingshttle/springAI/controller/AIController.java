package com.codingshttle.springAI.controller;

import com.codingshttle.springAI.dto.Movies;
import com.codingshttle.springAI.service.AIService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AIController {
    private final AIService aiService;

    @GetMapping("save")
    public boolean saveToVector(@RequestParam String query){
       return aiService.saveAsVector(query);
    }

    @GetMapping
    public List<Document> getVectorByQuery(@RequestParam  String query,
                                           @RequestParam(required = false) String genre,
                                           @RequestParam(required = false) Integer year,
                                           @RequestParam(required = false) Integer response,
                                           @RequestParam(required = false) Float rate
                                           ){
        return aiService.findSimilarByQuery(query,genre,year,response,rate);
    }

    @PostMapping
    public void loadMovies(@RequestBody List<Movies> movies){
        aiService.loadMovies(movies);
    }

    @DeleteMapping("/{id}")
    public String deleteMovie(@PathVariable String id) {
        aiService.deleteMovieById(id);
        return "Movie with ID " + id + " has been deleted from the vector store.";
    }
}
