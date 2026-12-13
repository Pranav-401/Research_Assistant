# AI Research Assistant

An AI-powered research assistant built with **Java 21, Spring Boot, and Google Gemini API**, with a Google Chrome Extension that lets users process selected webpage text directly from the browser.

The application uses a Spring Boot backend to communicate securely with Google's Gemini API. The Chrome Extension provides a browser-based interface for generating concise summaries and suggesting related topics from selected content.

The project maintains a clear separation between the browser extension, backend REST API, and external AI integration.

## Project Repositories

| Repository                                                                     | Description                                             |
| ------------------------------------------------------------------------------ | ------------------------------------------------------- |
| [Research_Assistant](https://github.com/Pranav-401/Research_Assistant)         | Java Spring Boot backend with Gemini API integration.   |
| [Assistant_Research_EXT](https://github.com/Pranav-401/Assistant_Research_EXT) | Chrome Extension built using HTML, CSS, and JavaScript. |

## Features

- **Text Summarization:** Generate concise summaries of selected webpage content.
- **Related Topics:** Suggest related topics and further reading based on selected content.
- **Chrome Side Panel:** Access the assistant directly inside Chrome.
- **Copy Results:** Copy generated AI responses.
- **Notes:** Save personal research notes using Chrome Storage.
- **Theme Support:** Switch between light and dark themes.
- **Backend API:** Process requests through a Spring Boot REST API.
- **Secure API Configuration:** Keep Gemini API credentials on the backend.

## Technology Stack

| Technology                   | Purpose                                    |
| ---------------------------- | ------------------------------------------ |
| Java 21                      | Backend programming language               |
| Spring Boot 4.2.0            | Application framework                      |
| Spring MVC                   | REST API development                       |
| Spring WebFlux – WebClient   | HTTP communication with Gemini             |
| Maven                        | Dependency management and build automation |
| Lombok                       | Reducing Java boilerplate                  |
| Jackson                      | JSON serialization and deserialization     |
| Google Gemini API            | AI-powered content processing              |
| HTML5, CSS3, JavaScript      | Chrome Extension interface                 |
| Chrome Extension Manifest V3 | Extension platform                         |
| Chrome Side Panel API        | Browser side panel                         |
| Chrome Scripting API         | Extracting selected webpage text           |
| Chrome Storage API           | Persisting notes and preferences           |
| Fetch API                    | Backend communication                      |
| Postman                      | REST API testing                           |

## Architecture

```text
+----------------------------------+
|         Google Chrome            |
|                                  |
|       Research Assistant         |
|          Side Panel              |
|                                  |
|   Summarize / Suggest / Notes    |
+----------------+-----------------+
                 |
                 | Extract Selected Text
                 v
+----------------------------------+
|       Chrome Extension           |
|                                  |
|          sidepanel.js            |
|                                  |
|        HTTP POST Request         |
+----------------+-----------------+
                 |
                 | JSON Request
                 v
+----------------------------------+
|       Spring Boot Backend        |
|                                  |
|         Spring MVC API           |
|                 |                |
|          ResearchService         |
|                 |                |
|          WebClient               |
+----------------+-----------------+
                 |
                 | HTTPS Request
                 v
+----------------------------------+
|         Google Gemini API        |
|                                  |
|        AI Content Processing     |
+----------------+-----------------+
                 |
                 | AI Response
                 v
+----------------------------------+
|       Spring Boot Backend        |
|                                  |
|         JSON Response            |
+----------------+-----------------+
                 |
                 v
+----------------------------------+
|       Chrome Extension           |
|                                  |
|       Display AI Response        |
+----------------------------------+
```

## Backend – Spring Boot

The backend exposes a REST API that receives selected text and the requested operation from the Chrome Extension.

**Endpoint:**

```http
POST http://localhost:8080/api/research/process
```

**Example request:**

```json
{
  "content": "Selected webpage text",
  "operation": "summarize"
}
```

Supported operations:

| Operation   | Description                                                                   |
| ----------- | ----------------------------------------------------------------------------- |
| `summarize` | Generates a clear and concise summary.                                        |
| `suggest`   | Suggests related topics and further reading using headings and bullet points. |

The backend processes the request, constructs an appropriate prompt, communicates with Gemini, and returns the generated response to the extension.

## Libraries and Why They Are Used

### 1. Spring Boot

Provides the foundation for building the backend application.

- Simplifies application configuration.
- Provides dependency injection and auto-configuration.
- Integrates with the Spring ecosystem.

### 2. Spring MVC

Used to expose REST endpoints and handle incoming HTTP requests.

- Provides controller-based request handling.
- Separates request handling from business logic.
- Makes backend functionality accessible to the Chrome Extension.

### 3. Spring WebFlux – WebClient

`WebClient` is used to send HTTP requests to Google's Gemini API.

- Provides a modern HTTP client.
- Supports reactive and non-blocking communication.
- Provides a fluent API for configuring HTTP requests.

**Architecture note:** The application uses Spring MVC for its REST API and WebClient for outbound HTTP communication. Calling `.block()` on WebClient makes that particular request wait synchronously for its response.

### 4. Lombok

Reduces repetitive Java code in model and DTO classes.

- `@Data` generates getters, setters, `toString()`, `equals()`, and `hashCode()`.
- `@Getter` and `@Setter` generate accessor methods.
- Constructor annotations reduce boilerplate.

### 5. Jackson

Used for JSON serialization and deserialization.

- Converts Java objects into JSON.
- Maps JSON responses into Java model classes.
- Helps process structured responses from external APIs.

### 6. Environment Variables

Used to manage sensitive configuration such as API keys.

- Avoids hardcoding credentials in source code.
- Keeps environment-specific configuration separate.
- Supports different development and deployment environments.

**Important:** Spring Boot does not load `.env` files automatically by default. A dotenv loader must be configured, or environment variables must be supplied through the operating system or deployment environment.

## Gemini API Integration

The project integrates with Google's Gemini Interactions API.

**Endpoint:**

```http
POST https://generativelanguage.googleapis.com/v1beta/interactions
```

**Example request:**

```json
{
  "model": "gemini-4-hydrogen",
  "input": "Explain how AI works in a few words"
}
```

The backend sends the request to Gemini and processes the returned response before passing the result to the Chrome Extension.

## Postman – API Testing

Postman is used to test and validate backend REST API endpoints independently of the Chrome Extension.

- Send HTTP requests such as POST.
- Inspect HTTP status codes and JSON responses.
- Validate request payloads.
- Debug backend and external API integration.

## Chrome Extension

The Chrome Extension provides the user-facing interface for the research assistant.

**Technologies:**

- HTML5
- CSS3
- JavaScript
- Chrome Extension Manifest V3

**Main capabilities:**

- Extract selected text from supported webpages.
- Choose between Summarize and Suggest operations.
- Send selected content to the Spring Boot backend.
- Display generated AI responses.
- Copy generated results.
- Save research notes.
- Switch between light and dark themes.

## Project Setup

### Prerequisites

- Java 21 or later
- Google Chrome
- Git
- Google Gemini API key

### 1. Clone the Backend Repository

```bash
git clone https://github.com/Pranav-401/Research_Assistant.git
cd Research_Assistant
```

### 2. Configure the Gemini API Key

**Windows PowerShell:**

```powershell
$env:GEMINI_KEY="YOUR_GEMINI_API_KEY"
```

Make sure `application.properties` contains:

```properties
spring.application.name=assistant

gemini.api.url=https://generativelanguage.googleapis.com/v1beta/interactions
gemini.api.key=${GEMINI_KEY}
```

### 3. Build the Backend

```powershell
.\mvnw.cmd clean compile
```

### 4. Run the Backend

```powershell
.\mvnw.cmd spring-boot:run
```

The backend will start at:

```text
http://localhost:8080
```

Keep the backend running while using the Chrome Extension.

### 5. Clone the Chrome Extension Repository

Open another terminal:

```bash
git clone https://github.com/Pranav-401/Assistant_Research_EXT.git
```

### 6. Load the Extension in Google Chrome

1. Open Google Chrome.
2. Navigate to `chrome://extensions`.
3. Enable **Developer mode** using the toggle in the top-right corner.
4. Click **Load unpacked**.
5. Select the cloned `Assistant_Research_EXT` project folder.
6. The Research Assistant extension should appear in your installed extensions.

### 7. Pin the Extension to the Chrome Toolbar

1. Click the **Extensions** puzzle-piece icon in Chrome.
2. Find **Research Assistant** in the extensions list.
3. Click the pin icon next to it.
4. The Research Assistant icon should now appear directly in the Chrome toolbar.

### 8. Use the Research Assistant

1. Open a normal webpage.
2. Select the text you want to research.
3. Click the pinned Research Assistant icon.
4. Choose **Summarize** or **Suggest**.
5. Click the action button to process the selected content.
6. View the generated response in the side panel.

**Note:** The Spring Boot backend must be running at `http://localhost:8080`. Chrome-restricted pages, such as `chrome://` pages and the Chrome Web Store, do not allow normal extension script injection.

## Learning Outcomes

This project provides practical experience with:

- Java backend development.
- Spring Boot application architecture.
- REST API design and integration.
- Dependency injection and service-layer design.
- HTTP communication using WebClient.
- JSON processing and DTO design.
- External AI API integration.
- Chrome Extension development using Manifest V3.
- Browser APIs and frontend-backend communication.
- Secure configuration management.

## Future Improvements

- Add more AI-powered research operations.
- Improve error handling and response validation.
- Introduce unit and integration tests.
- Add research history.
- Support exporting saved notes.
- Improve webpage content extraction.

---

**Built with Java, Spring Boot, Google Gemini API, and JavaScript.**
