package ai;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * Minimal client for the Groq Chat Completions API (OpenAI-compatible).
 * Uses only java.net.http to keep the workshop project dependency-free.
 * For production use, replace the hand-rolled JSON handling below with
 * a proper library (e.g. Gson or org.json).
 */
public class GroqClient {

    private static final String ENDPOINT = "https://api.groq.com/openai/v1/chat/completions";
    private static final String DEFAULT_MODEL = "openai/gpt-oss-20b";

    private final String apiKey;
    private final String model;
    private final HttpClient httpClient;

    public GroqClient(String apiKey) {
        this(apiKey, DEFAULT_MODEL);
    }

    public GroqClient(String apiKey, String model) {
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException(
                    "Missing GROQ_API_KEY. Set it as an environment variable before running the app.");
        }
        this.apiKey = apiKey;
        this.model = model;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    /** Sends a system + user prompt and returns the generated text content. */
    public String generateText(String systemPrompt, String userPrompt) throws Exception {
        String body = "{"
                + "\"model\":\"" + escape(model) + "\","
                + "\"temperature\":0.8,"
                + "\"messages\":["
                + "{\"role\":\"system\",\"content\":\"" + escape(systemPrompt) + "\"},"
                + "{\"role\":\"user\",\"content\":\"" + escape(userPrompt) + "\"}"
                + "]}";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(ENDPOINT))
                .timeout(Duration.ofSeconds(30))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + apiKey)
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("Groq API error (HTTP " + response.statusCode() + "): " + response.body());
        }

        return extractContent(response.body());
    }

    /**
     * Minimal JSON extraction for the "content" field of the first choice.
     * Walks the raw string instead of using a JSON library, resolving
     * basic escape sequences along the way.
     */
    private String extractContent(String json) {
        String marker = "\"content\":\"";
        int start = json.indexOf(marker);
        if (start == -1) {
            throw new RuntimeException("Unexpected Groq response format: " + json);
        }
        start += marker.length();

        StringBuilder sb = new StringBuilder();
        for (int i = start; i < json.length(); i++) {
            char c = json.charAt(i);
            if (c == '\\' && i + 1 < json.length()) {
                char next = json.charAt(i + 1);
                switch (next) {
                    case 'n': sb.append('\n'); i++; break;
                    case 't': sb.append('\t'); i++; break;
                    case '"': sb.append('"'); i++; break;
                    case '\\': sb.append('\\'); i++; break;
                    default: sb.append(next); i++;
                }
            } else if (c == '"') {
                break;
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private String escape(String s) {
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "");
    }
}
