package org.fanbo.subsync.controller;
import org.fanbo.subsync.dto.TranslationRequest;
import org.fanbo.subsync.dto.TranslationResponse;
import org.fanbo.subsync.service.TranslationService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class TranslationController {


    @Value("${spring.application.name}")
    private String appName;

    private final TranslationService translationService;


    public TranslationController(TranslationService translationService) {
        this.translationService = translationService;
    }

    @GetMapping("/")
    public String index() {
        System.out.println("SubSync is running.");
        System.out.println("appName: " + appName);

        return "hello mate";
    }

    @PostMapping("/translate")
    public TranslationResponse translateText(@RequestBody TranslationRequest request){
        return translationService.translateText(request);
    }




}
