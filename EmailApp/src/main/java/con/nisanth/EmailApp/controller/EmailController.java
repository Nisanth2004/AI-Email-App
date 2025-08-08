package con.nisanth.EmailApp.controller;

import con.nisanth.EmailApp.dto.EmailRequest;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class EmailController {

    @Value("${groq.api.key}")
    private String apiKey;

    @Autowired
    private JavaMailSender mailSender;

    @PostMapping("/generate")
    public ResponseEntity<String> generateEmail(@RequestBody EmailRequest request) {
        try {
            HttpClient client = HttpClient.newHttpClient();
            String body = """
                {
                  "messages": [{"role": "user", "content": "%s"}],
                  "model": "llama3-8b-8192"
                }
                """.formatted(request.getPrompt());

            HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create("https://api.groq.com/openai/v1/chat/completions"))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

            HttpResponse<String> response = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            // Parse JSON to get content
            String responseBody = response.body();
            String content = responseBody.split("\"content\":\"")[1].split("\"")[0].replace("\\n", "\n");

            return ResponseEntity.ok(content);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("AI Error");
        }
    }

    @PostMapping("/send")
    public ResponseEntity<String> sendEmail(@RequestBody EmailRequest request) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(request.getTo());
            message.setSubject(request.getSubject());
            message.setText(request.getBody());
            mailSender.send(message);
            return ResponseEntity.ok("Email sent successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Email sending failed.");
        }
    }
}
