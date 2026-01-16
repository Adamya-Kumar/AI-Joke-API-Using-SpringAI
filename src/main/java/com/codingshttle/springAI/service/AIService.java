package com.codingshttle.springAI.service;

import com.codingshttle.springAI.dto.Movies;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.Filter;
import org.springframework.ai.vectorstore.filter.FilterExpressionBuilder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class AIService {
        private final VectorStore vectorStore;

        public AIService(VectorStore vectorStore) {
            this.vectorStore = vectorStore;
        }

        public boolean saveAsVector(String jokeContent) {
            Document document = new Document(jokeContent);
            vectorStore.add(List.of(document));
            return true;
        }

        public List<Document> findSimilarByQuery(String query,String genre,Integer year,
                                                 Integer response,Float rate) {
            FilterExpressionBuilder b = new FilterExpressionBuilder();
            Filter.Expression expression = null;

            if (genre != null && year != null) {
                // Example: genre == 'Action' AND year >= 2015
                expression = b.and(b.eq("genre", genre), b.gte("year", year)).build();
            } else if (genre != null) {
                expression = b.eq("genre", genre).build();
            } else if (year != null) {
                expression = b.gte("year", year).build();
            }
            return vectorStore.similaritySearch(SearchRequest.builder()
                    .query(query)
                    .topK(response)
                    .similarityThreshold(rate)
                    .build());
        }


    public void loadMovies(List<Movies> movies) {
        List<Document> documents = movies.stream()
                .map(movie -> {
                    String uniqueId = UUID.randomUUID().toString();
                    Map<String, Object> metadata = Map.of(
                            "title", movie.title(),
                            "genre", movie.genre(),
                            "year", movie.year()
                    );

                    // The content is what the AI will "read" to create the vector
                    return new Document(uniqueId, movie.description(), metadata);
                })
                .toList();

        // This performs a bulk insert into pgvector
        vectorStore.add(documents);
    }
    public void deleteMovieById(String id) {
        // Spring AI's delete method expects a List of IDs
        vectorStore.delete(List.of(id));
    }

}

