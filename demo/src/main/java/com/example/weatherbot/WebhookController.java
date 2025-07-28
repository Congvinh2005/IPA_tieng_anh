package com.example.weatherbot;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.*;
import java.net.http.*;
import java.util.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
public class WebhookController {

    private final String VERIFY_TOKEN = "isJustRandom";
    private final String PAGE_ACCESS_TOKEN = "EAASEzD8i31UBPJdlOQZAMlwbhOLPBZCODUs7Yr8LgJZC0nOhv1xVH4QeloOTrspyuuyomf3MTlU8vLkE6dz1wH1VZBOpqOCBZCMot3PcokO4qdEGeOGqeUeZC8uImTb3JGOZCaQjuYmam4EIAo84mDsegk8ftc00JS6CMsB2JbyJVGTD9LdZBNlFmeaN40fFedlY2hXAtoY7152mGTdIitcJTuf7ZAgZDZD";
    private final WeatherService weatherService = new WeatherService();


    @GetMapping("/webhook")
    public ResponseEntity<String> verify(@RequestParam("hub.mode") String mode,
                                         @RequestParam("hub.verify_token") String token,
                                         @RequestParam("hub.challenge") String challenge) {
        if ("subscribe".equals(mode) && VERIFY_TOKEN.equals(token)) {
            return ResponseEntity.ok(challenge);
        } else {
            return ResponseEntity.status(403).body("Verification failed");
        }
    }

    @PostMapping("/webhook")
    public void handleMessage(@RequestBody Map<String, Object> payload) {
        var entry = ((List<Map<String, Object>>) payload.get("entry")).get(0);
        var messaging = ((List<Map<String, Object>>) entry.get("messaging")).get(0);
        var senderId = ((Map<String, String>) messaging.get("sender")).get("id");
        var messageText = ((Map<String, Object>) messaging.get("message")).get("text").toString();

        try {
            String reply = weatherService.getWeather(messageText);
            sendMessage(senderId, reply);
        } catch (Exception e) {
            sendMessage(senderId, "Xin lỗi, tôi không lấy được thời tiết.");
        }
    }

    private void sendMessage(String recipientId, String messageText) {
        String url = "https://graph.facebook.com/v19.0/me/messages?access_token=" + PAGE_ACCESS_TOKEN;

        Map<String, Object> message = Map.of(
            "recipient", Map.of("id", recipientId),
            "message", Map.of("text", messageText)
        );

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .POST(HttpRequest.BodyPublishers.ofString(new ObjectMapper().writeValueAsString(message)))
                .header("Content-Type", "application/json")
                .build();

            client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
