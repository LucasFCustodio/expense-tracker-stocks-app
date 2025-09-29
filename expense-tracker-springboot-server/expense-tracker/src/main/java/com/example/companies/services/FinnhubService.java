
package com.example.companies.service;

import com.example.companies.controllers.FinnhubController;
// For Spring annotations
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

// The modern Spring tool for making HTTP requests to other APIs
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class FinnhubService {

    //private variables
    private static final String baseURL = "https://finnhub.io/api/v1";

    // This will hold the API key injected from application.properties
    @Value("${finnhub.api.key}")
    private String apiKey;
    private final WebClient webClient;

    // Constructor to initialize WebClient
    public FinnhubService(WebClient.Builder webClientBuilder) {
        // We use the builder to create a WebClient instance that is pre-configured
        // with the base URL for all our future API calls.
        this.webClient = webClientBuilder.baseUrl(FINNHUB_BASE_URL).build();
    }

    @PostConstruct
    public void init() {
        System.out.println("Finnhub Service has been created.");
        if (apiKey == null || apiKey.isEmpty() || apiKey.equals("YOUR_NEW_FINNHUB_API_KEY_GOES_HERE")) {
            System.err.println("❌ ERROR: Finnhub API Key is not configured!");
        } else {
            System.out.println("✅ Finnhub API Key loaded successfully.");
        }
    }
}