# Spring AI - API Generator Application

![Spring AI Preview 1](src/main/resources/static/img.png)

![Spring AI Preview 2](src/main/resources/static/img_1.png)

    What's new in this update

- Added `AIController` which provides AI/vector-store endpoints (save, search, bulk-load movies, delete). See `src/main/java/com/codingshttle/springAI/controller/AIController.java`.
- Clarified controllers in the README: differences between `@Controller` and `@RestController`, and guidance to use `ResponseEntity<T>` or `@ResponseBody` when you need control over status/headers.
- Included references to the static preview images present in `src/main/resources/static/` (`img.png` and `img_1.png`). To add another image (for example `img_2.png`), place it in the same static folder and reference it from the README like: `![New image](src/main/resources/static/img_2.png)`.

Note: This change updates only the `README.md` documentation — controller code was not modified in this commit.

## Project Overview

This is a demonstration project built for the **Coding Shuttle Spring Boot Course** that showcases the integration of Spring AI with OpenAI's language models to create an interactive joke generation service.

## Features

- **AI-Powered Joke Generation**: Uses OpenAI's GPT-4o-mini model to generate jokes
- **Customizable Joke Parameters**:
  - Topic selection
  - Complexity level (1-10 scale)
  - Category specification
  - Dark humor toggle
- **RESTful API**: Easy-to-use REST endpoints for generating jokes
- **Spring AI Integration**: Leverages Spring AI framework for seamless LLM integration
- **Structured Response Format**: Returns jokes in a structured format with setup and punchline

## Tech Stack

### Core Framework
- **Spring Boot 3.5.9**
- **Java 21**
- **Maven** (Build Tool)

### Dependencies
- **Spring Web Starter**: For REST API endpoints
- **Spring AI 1.1.2**: LLM integration framework
- **OpenAI Starter**: GPT model integration
- **Lombok**: Reduces boilerplate code

### Optional Dependencies
- Ollama support (commented out) for local LLM alternatives

## Project Structure

```
springAI/
├── src/
│   ├── main/
│   │   ├── java/com/codingshttle/springAI/
│   │   │   ├── SpringAiApplication.java          # Main application entry point
│   │   │   ├── config/
│   │   │   │   └── AIConfig.java                 # AI configuration setup
│   │   │   ├── controller/
│   │   │   │   ├── AIController.java             # AI-related endpoints (vector store)
│   │   │   │   └── JokeController.java           # REST endpoints
│   │   │   ├── service/
│   │   │   │   └── AIService.java                 # Business logic for joke generation
│   │   │   └── dto/
│   │   │       └── Joke.java                      # Data transfer object
│   │   └── resources/
│   │       └── application.properties              # Application configuration
│   └── test/
│       └── java/com/codingshttle/springAI/
│           ├── AIServiceTest.java
│           └── SpringAiApplicationTests.java
└── pom.xml                                        # Maven dependencies configuration
```

## Controllers

This project uses controller classes to expose the API.

- `@RestController` (used by `JokeController` and `AIController`) is the simplest way to build REST endpoints. It acts like `@Controller` + `@ResponseBody` and returns data (usually JSON) directly from handler methods.

- `@Controller` is the traditional web controller used for returning views (Thymeleaf, JSP, etc.). If you use `@Controller` for REST endpoints, return types typically use `@ResponseBody` or `ResponseEntity<T>` to send JSON or other response formats.

Reference controllers in this project:
- `src/main/java/com/codingshttle/springAI/controller/JokeController.java` — annotated with `@RestController`, it directly returns the `Joke` DTO produced by `AIService`.
- `src/main/java/com/codingshttle/springAI/controller/AIController.java` — annotated with `@RestController`, provides AI/vector-store related endpoints for saving queries, searching the vector store, loading movie data, and deleting entries. It uses the `Movies` DTO for bulk load and returns `org.springframework.ai.document.Document` objects for search results.

Note: When you need more control over HTTP status, headers, or content-type, prefer returning `ResponseEntity<T>` from your controller method. `@ResponseBody` can be used on specific methods with `@Controller`.

## API Endpoints

### Get Joke
**Endpoint**: `GET /api/joke`

**Request Body** (JSON):
```json
{
  "topic": "programming",
  "score": 7,
  "category": "tech",
  "isDarkJoke": false,
  "content": ""
}
```

**Response** (JSON):
```json
{
  "topic": "programming",
  "score": 7,
  "category": "tech",
  "isDarkJoke": false,
  "content": "Setup here... Punchline here!"
}
```

**Parameters**:
- `topic` (String): The subject of the joke
- `score` (int): Complexity level (1-10, where 10 is most complex)
- `category` (String): Joke category/type
- `isDarkJoke` (boolean): Include dark humor (true/false)
- `content` (String): Will be populated by the AI service

### AI / Vector Store Endpoints
These endpoints are provided by `AIController` and are available under the `/api/ai` base path.

- `GET /api/ai/save?query={text}`
  - Purpose: Save the provided query as a vector in the store.
  - Response: `boolean` (true if saved successfully)

- `GET /api/ai?query={text}[&genre={genre}][&year={year}][&response={response}][&rate={rate}]`
  - Purpose: Search the vector store for documents similar to `query`. Optional filters: `genre`, `year`, `response`, `rate`.
  - Response: `List<Document>` (from `org.springframework.ai.document.Document`) — each document represents a matched vector record.

- `POST /api/ai` with JSON body (array of `Movies`)
  - Purpose: Bulk-load movie records into the vector store.
  - Body: `List<Movies>` where `Movies` is the DTO located at `src/main/java/com/codingshttle/springAI/dto/Movies.java`.
  - Response: `void` (service handles loading)

- `DELETE /api/ai/{id}`
  - Purpose: Delete a movie/document by its vector store id.
  - Response: `String` confirmation message

## Configuration

### Application Properties
Located in `src/main/resources/application.properties`:

```properties
# Application name
spring.application.name=springAI

# OpenAI Configuration
spring.ai.openai.api-key=YOUR_API_KEY_HERE
spring.ai.openai.chat.options.model=gpt-4o-mini
spring.ai.openai.chat.options.temperature=0.9

# Logging
logging.level.org.springframework.ai.chat.client=DEBUG
```

### Setup Instructions

1. **Clone/Download the Project**
   ```bash
   cd d:\Coding\Coding Shuttle SpringBoot Course\springAI
   ```

2. **Configure OpenAI API Key**
   - Sign up at [OpenAI Platform](https://platform.openai.com)
   - Generate an API key
   - Update `application.properties` with your API key:
     ```properties
     spring.ai.openai.api-key=sk-YOUR_API_KEY_HERE
     ```

3. **Build the Project**
   ```bash
   mvn clean install
   ```

4. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```
   
   The application will start on `http://localhost:8080`

## How It Works

1. **User sends a request** to the `/api/joke` endpoint with joke parameters
2. **JokeController** receives the request and passes it to **AIService**
3. **AIService**:
   - Creates a system prompt that instructs the AI to act as a standup comedian
   - Uses a `PromptTemplate` to render the prompt with user parameters
   - Calls OpenAI's GPT-4o-mini model via Spring AI's **ChatClient**
4. **AI generates a joke** based on the parameters
5. **Response is returned** with the generated joke content

## Code Highlights

### AI Service
The `AIService` class handles all AI interactions:
- Uses a system prompt that instructs the AI to generate jokes in the style of Indian standup comedian Samay Raina
- Leverages Spring AI's `PromptTemplate` for dynamic prompt generation
- Implements `SimpleLoggerAdvisor` for debugging and monitoring

### Controller
The `JokeController` provides a clean REST interface:
- Single endpoint `/api/joke` for joke requests
- Uses Lombok's `@RequiredArgsConstructor` for dependency injection
- RESTful design for easy integration

## Testing

Unit tests are provided in the `test` directory:
- `AIServiceTest.java`: Tests for the joke generation service
- `SpringAiApplicationTests.java`: Application context tests

Run tests with:
```bash
mvn test
```

## Alternative Configuration

The project includes commented-out support for **Ollama** (local LLM):
```properties
# Uncomment to use local Ollama instead of OpenAI
# spring.ai.ollama.base-url=http://localhost:11434
# spring.ai.ollama.chat.options.model=qwen3:8b
```

To use Ollama:
1. Install [Ollama](https://ollama.ai)
2. Comment out OpenAI configuration
3. Uncomment Ollama configuration in `application.properties`
4. Update Maven dependencies if needed

## Future Enhancements

- Add authentication/authorization
- Implement joke history/storage
- Add more joke parameters and customization options
- Create a web UI for better user experience
- Implement caching for improved performance
- Add support for multiple AI models

## Requirements

- Java 21 or higher
- Maven 3.8.1 or higher
- OpenAI API key (or local Ollama setup)
- Internet connection for OpenAI API calls

## Troubleshooting

### API Key Error
- Verify API key is valid and has sufficient credits
- Check the key is correctly set in `application.properties`

### Connection Issues
- Ensure OpenAI API is accessible from your network
- Check firewall settings if behind a corporate proxy

### Build Errors
- Run `mvn clean install` to clear Maven cache
- Verify Java 21 is installed: `java -version`

## Course Reference

This project is part of the **Coding Shuttle Spring Boot Course** and demonstrates:
- Spring Boot application setup and configuration
- REST API development
- Dependency injection and component management
- Integration with external APIs
- Lombok usage for code reduction

## License

This is a course project. Modify and use as needed for learning purposes.

## Support

For issues or questions about the course, refer to Coding Shuttle course materials.

---

**Last Updated**: January 2026
**Version**: 0.0.1-SNAPSHOT
**Spring Boot Version**: 3.5.9
**Java Version**: 21
