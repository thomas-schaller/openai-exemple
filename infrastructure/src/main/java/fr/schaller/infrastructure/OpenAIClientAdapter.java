package fr.schaller.infrastructure;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import fr.schaller.model.AIResponse;
import fr.schaller.model.Prompt;
import fr.schaller.port.AIClientPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Slf4j
@Component
public class OpenAIClientAdapter implements AIClientPort {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();
    private final String apiKey = System.getenv("OPENAI_API_KEY");
    private final URI OPEN_AI=URI.create("https://api.openai.com/v1/responses");

    @Override
    public AIResponse ask(Prompt prompt) {
        log.warn("key:"+apiKey);
        String body = """
                {
                "model": "gpt-5.4",
                "input": "Say this is a test",
                }
                """.formatted(
                        prompt.content().replace("\"", "\\\""),prompt.temperature()
                  );
        HttpRequest request = HttpRequest.newBuilder()
                .uri(OPEN_AI)
                .header("Content-Type","application/json")
                .header("Authorization","Bearer "+ apiKey)
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        HttpResponse<String> response;
        try {
            response =
                    httpClient.send(request,HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            log.error("erreur:",e);
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            log.error("erreur:",e);
            throw new RuntimeException(e);
        }
        JsonNode root = null;
        try {
            root = mapper.readTree(response.body());
            log.warn(root.asText());
        } catch (JsonProcessingException e) {
            log.error("erreur:", e);
            throw new RuntimeException(e);
        }
        if (HttpStatusCode.valueOf(response.statusCode() ).is2xxSuccessful()) {
            String text = root
                    .path("output")
                    .get(0)
                    .path("content")
                    .get(0)
                    .path("text")
                    .asText();

            return new AIResponse(text);
        }
        else {
            JsonNode error= root.path("error");
            String messageError = "Erreur sur appel à OpenAPI avec code retour : "+ response.statusCode()
                    + " "+ error.path("code").asText()  + " "+ error.path("message").asText();
            log.error(messageError);
           throw new RuntimeException(messageError);
        }








    }
}
