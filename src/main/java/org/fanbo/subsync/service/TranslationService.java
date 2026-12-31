package org.fanbo.subsync.service;

import org.fanbo.subsync.dto.TranslationRequest;
import org.fanbo.subsync.dto.TranslationResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.json.JsonMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



@Service
public class TranslationService {
    private static final Logger logger = LoggerFactory.getLogger(TranslationService.class);
    private final RestClient client;
    public TranslationService(RestClient.Builder builder){
        this.client = builder.build();

    }

    public TranslationResponse translateText(TranslationRequest request){
        logger.info("Original: {}", request.getQ());

        TranslationResponse response = client.post()
                .uri("http://localhost:5000/translate")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(TranslationResponse.class);

        logger.info("Translated: {}", response.getTranslatedText());

        return response;

    }


}
