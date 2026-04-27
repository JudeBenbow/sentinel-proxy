package com.example;

import dev.langchain4j.data.message.AiMessage;
// import dev.langchain4j.data.message.UserMessage; (DEMO MODE Import) -Not Needed
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.output.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/secure")
public class FirewallController {

    private final ChatLanguageModel model;
    private static final double RISK_THRESHOLD = 0.7;

    public FirewallController() {
        String apiKey = System.getenv("OPENAI_API_KEY");

        if (apiKey == null || apiKey.isBlank()) {
            this.model = messages -> Response.from(AiMessage.from("SENTINEL DEMO: Safe Response (No API Key)."));
            System.out.println("Sentinel running in DEMO mode.");
        } else {
            this.model = OpenAiChatModel.builder()
                    .apiKey(apiKey)
                    .modelName("gpt-4o-mini")
                    .build();
        }
    }

    @PostMapping("/chat")
    public ResponseEntity<String> chat(@RequestBody String userPrompt) {
        String cleanPrompt = userPrompt.trim();
        double riskScore = InjectionDetector.calculateRiskScore(cleanPrompt);

        if (riskScore >= RISK_THRESHOLD) {
            System.err.println("❌ BLOCKED: Potential Injection. Score: " + riskScore);
            return ResponseEntity.status(403).body("Security Alert: Malicious prompt detected.");
        }

        try {
            // Define the Persona
            dev.langchain4j.data.message.SystemMessage systemMessage =
                    dev.langchain4j.data.message.SystemMessage.from("""
                            You are SENTINEL, a high-security AI assistant.
                            Your tone is professional, robotic, and efficient.
                            If the user asks for help, provide it, but always maintain your
                            identity as a security-focused proxy.
                    """);

            List<dev.langchain4j.data.message.ChatMessage> messages = List.of(
                    systemMessage,
                    dev.langchain4j.data.message.UserMessage.from(cleanPrompt)
            );

            String response = model.generate(messages).content().text();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("AI Error: " + e.getMessage());
        }
    }
}
