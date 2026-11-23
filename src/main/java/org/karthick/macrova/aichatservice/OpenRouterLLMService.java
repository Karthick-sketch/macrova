package org.karthick.macrova.aichatservice;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.karthick.macrova.aichatservice.model.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OpenRouterLLMService implements LLMService {

  private static final String URL =
    "https://openrouter.ai/api/v1/chat/completions";

  private final RestClient restClient;
  private final String model;
  private final String apiKey;

  public OpenRouterLLMService(
    RestClient restClient,
    @Value("${llm.openrouter.model}") String model,
    @Value("${llm.openrouter.api-key}") String apiKey
  ) {
    this.restClient = restClient;
    this.model = model;
    this.apiKey = apiKey;
  }

  @Override
  public String chat(ChatModel chatModel) throws JsonProcessingException {
    ResponseEntity<String> response = restClient
      .post()
      .uri(URL)
      .headers(headers -> headers.addAll(getHeaders()))
      .retrieve()
      .toEntity(String.class);
    return getContent(response.getBody());
  }

  @Override
  public String foodSuggestChat(String prompt) throws JsonProcessingException {
    return chat(buildFoodSuggestChatModel(prompt));
  }

  @Override
  public String retryChat(String prompt) throws JsonProcessingException {
    return chat(buildRetryChatModel(prompt));
  }

  private HttpHeaders getHeaders() {
    HttpHeaders headers = new HttpHeaders();
    headers.add(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
    headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
    return headers;
  }

  private String getContent(String body) throws JsonProcessingException {
    ObjectMapper mapper = new ObjectMapper();
    JsonNode rootNode = mapper.readTree(body);
    JsonNode contentNode = rootNode
      .path("choices")
      .path(0)
      .path("message")
      .path("content");
    return contentNode.asText();
  }

  private ChatModel buildFoodSuggestChatModel(String prompt) {
    ChatModel chatModel = new ChatModel();
    chatModel.setModel(model);
    chatModel.setMessages(
      List.of(
        new MessageModel("system", AIPrompts.getFoodSuggestSystemPrompt()),
        new MessageModel("user", prompt)
      )
    );
    // TODO: set recommended property values
    chatModel.setTemperature(0.3);
    chatModel.setMax_tokens(-1);
    chatModel.setStream(false);
    return chatModel;
  }

  private ChatModel buildRetryChatModel(String prompt) {
    ChatModel chatModel = new ChatModel();
    chatModel.setModel(model);
    chatModel.setMessages(
      List.of(
        new MessageModel("system", AIPrompts.getRetrySystemPrompt()),
        new MessageModel("user", prompt)
      )
    );
    // TODO: set recommended property values
    chatModel.setTemperature(0.3);
    chatModel.setMax_tokens(-1);
    chatModel.setStream(false);
    return chatModel;
  }
}
