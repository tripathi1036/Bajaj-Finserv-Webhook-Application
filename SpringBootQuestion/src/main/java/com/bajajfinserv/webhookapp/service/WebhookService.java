package com.bajajfinserv.webhookapp.service;

import com.bajajfinserv.webhookapp.model.SolutionRequest;
import com.bajajfinserv.webhookapp.model.WebhookRequest;
import com.bajajfinserv.webhookapp.model.WebhookResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebhookService {

    private final RestTemplate restTemplate;
    private static final String GENERATE_WEBHOOK_URL = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
    
    @Value("${app.user.name}")
    private String userName;
    
    @Value("${app.user.regNo}")
    private String userRegNo;
    
    @Value("${app.user.email}")
    private String userEmail;

    public WebhookService() {
        this.restTemplate = new RestTemplate();
    }

    public WebhookResponse generateWebhook() {
        // Create request body with user details
        WebhookRequest request = new WebhookRequest(userName, userRegNo, userEmail);

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // Create HTTP entity
        HttpEntity<WebhookRequest> httpEntity = new HttpEntity<>(request, headers);

        // Send POST request
        System.out.println("Sending request to generate webhook...");
        ResponseEntity<WebhookResponse> response = restTemplate.postForEntity(
                GENERATE_WEBHOOK_URL, httpEntity, WebhookResponse.class);

        if (response.getBody() == null) {
            throw new RuntimeException("Failed to generate webhook: empty response");
        }

        WebhookResponse webhookResponse = response.getBody();
        System.out.println("Webhook generated successfully");
        System.out.println("Webhook URL: " + webhookResponse.getWebhook());
        System.out.println("Access Token: " + (webhookResponse.getAccessToken() != null ? "Received" : "Not received"));

        return webhookResponse;
    }

    public String getSqlQuery() {
        // Extract last two digits of registration number
        int lastTwoDigits = Integer.parseInt(userRegNo.substring(userRegNo.length() - 2));
        
        System.out.println("Registration number: " + userRegNo);
        System.out.println("Last two digits: " + lastTwoDigits);

        // Determine question based on odd/even
        if (lastTwoDigits % 2 == 1) {
            // Odd - Question 1
            System.out.println("Assigned Question 1 (Odd)");
            // This is a placeholder - in a real scenario, you would implement the actual SQL solution
            // based on the Google Drive link provided for Question 1
            return "SELECT * FROM users WHERE status = 'active' ORDER BY created_date DESC";
        } else {
            // Even - Question 2
            System.out.println("Assigned Question 2 (Even)");
            // This is a placeholder - in a real scenario, you would implement the actual SQL solution
            // based on the Google Drive link provided for Question 2
            return "SELECT department, COUNT(*) as employee_count FROM employees GROUP BY department HAVING COUNT(*) > 5";
        }
    }

    public void submitSolution(String webhookUrl, String accessToken, String sqlQuery) {
        // Create solution request
        SolutionRequest solutionRequest = new SolutionRequest(sqlQuery);

        // Set headers with JWT token
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        // Use the access token as provided (it may already include Bearer prefix)
        headers.set("Authorization", accessToken);

        // Create HTTP entity
        HttpEntity<SolutionRequest> httpEntity = new HttpEntity<>(solutionRequest, headers);

        // Submit solution
        System.out.println("Submitting solution to webhook...");
        System.out.println("SQL Query: " + sqlQuery);
        
        try {
            ResponseEntity<String> response = restTemplate.postForEntity(
                    webhookUrl, httpEntity, String.class);
            
            System.out.println("Solution submitted successfully");
            System.out.println("Response: " + response.getBody());
            System.out.println("Status Code: " + response.getStatusCode());
        } catch (Exception e) {
            System.err.println("Error submitting solution: " + e.getMessage());
            e.printStackTrace();
        }
    }
}