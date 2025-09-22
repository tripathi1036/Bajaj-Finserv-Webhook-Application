package com.bajajfinserv.webhookapp.component;

import com.bajajfinserv.webhookapp.model.WebhookResponse;
import com.bajajfinserv.webhookapp.service.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    @Autowired
    private WebhookService webhookService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("============================================");
        System.out.println("Starting Bajaj Finserv Webhook Application");
        System.out.println("============================================");

        try {
            // Step 1: Generate webhook
            WebhookResponse webhookResponse = webhookService.generateWebhook();

            // Step 2: Get SQL query based on registration number  
            String sqlQuery = webhookService.getSqlQuery();

            // Step 3: Submit solution
            webhookService.submitSolution(
                    webhookResponse.getWebhook(),
                    webhookResponse.getAccessToken(),
                    sqlQuery
            );

            System.out.println("============================================");
            System.out.println("Application flow completed successfully!");
            System.out.println("============================================");

        } catch (Exception e) {
            System.err.println("Error during application execution: " + e.getMessage());
            e.printStackTrace();
        }
    }
}