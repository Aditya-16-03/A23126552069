package com.example.loggingmiddlewarespringboot.LogHandling;


import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AffordMedLogger {

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String LOG_URL =
            "http://4.224.186.213/evaluation-service/logs";

    private static final String ACCESS_TOKEN ="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJNYXBDbGFpbXMiOnsiYXVkIjoiaHR0cDovLzIwLjI0NC41Ni4xNDQvZXZhbHVhdGlvbi1zZXJ2aWNlIiwiZW1haWwiOiJiYWRpZ2FudGlhZGl0eWF2YXJkaGFuLjIzLmNzbUBhbml0cy5lZHUuaW4iLCJleHAiOjE3ODIxOTIwODUsImlhdCI6MTc4MjE5MTE4NSwiaXNzIjoiQWZmb3JkIE1lZGljYWwgVGVjaG5vbG9naWVzIFByaXZhdGUgTGltaXRlZCIsImp0aSI6IjBmODIxYjY5LTQ4ZTYtNDdmNC05MWQ3LTJiMjdmNjBiODY4YyIsImxvY2FsZSI6ImVuLUlOIiwibmFtZSI6ImJhZGlnYW50aSBhZGl0eWEgdmFyZGhhbiIsInN1YiI6IjhhOTMyZThhLWZkNjYtNGM3Yi1hMGVkLWE4MDdhM2I4ZWUzYyJ9LCJlbWFpbCI6ImJhZGlnYW50aWFkaXR5YXZhcmRoYW4uMjMuY3NtQGFuaXRzLmVkdS5pbiIsIm5hbWUiOiJiYWRpZ2FudGkgYWRpdHlhIHZhcmRoYW4iLCJyb2xsTm8iOiJhMjMxMjY1NTIwNjkiLCJhY2Nlc3NDb2RlIjoiTVRxeGFyIiwiY2xpZW50SUQiOiI4YTkzMmU4YS1mZDY2LTRjN2ItYTBlZC1hODA3YTNiOGVlM2MiLCJjbGllbnRTZWNyZXQiOiJkUFlIR2R0Y3hNcU5ZQmZWIn0.h9m4vRJ-C4O3X7bkc-rL-xlmC1u3TKULRaY-8d97uv8";

    public void log(String stack,
                    String level,
                    String packageName,
                    String message) {

        LogRequest request =
                new LogRequest(stack, level, packageName, message);

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_JSON);

        headers.setBearerAuth(ACCESS_TOKEN);

        HttpEntity<LogRequest> entity =
                new HttpEntity<>(request, headers);

        try {
            ResponseEntity<String> response =
                    restTemplate.postForEntity(
                            LOG_URL,
                            entity,
                            String.class
                    );

            System.out.println(response.getBody());

        } catch (Exception e) {
            System.out.println(
                    "Failed to send log: "
                            + e.getMessage()
            );
        }
    }
}